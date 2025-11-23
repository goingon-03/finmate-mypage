package com.finmate.backend.mypage.application;

import com.finmate.backend.mypage.domain.OptionalProfile;
import com.finmate.backend.mypage.domain.OptionalProfileRepository;
import com.finmate.backend.mypage.domain.User;
import com.finmate.backend.mypage.domain.UserInterest;
import com.finmate.backend.mypage.domain.UserInterestRepository;
import com.finmate.backend.mypage.domain.UserRepository;
import com.finmate.backend.mypage.dto.MePatchRequest;
import com.finmate.backend.mypage.dto.MeResponse;
import com.finmate.backend.mypage.dto.OptionalProfilePutRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class MeService {

    private final UserInterestRepository userInterestRepository;
    private final OptionalProfileRepository optionalProfileRepository;
    private final UserRepository userRepository;

    /**
     * 파일 업로드 베이스 디렉토리
     * application.properties 의 app.upload-dir 값을 사용.
     * 예: C:/Users/사용자명/finmate-uploads
     */
    @Value("${app.upload-dir}")
    private String uploadBaseDir;

    // 내 정보 조회
    public MeResponse getMe(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        List<String> interests = userInterestRepository.findByUserId(userId)
                .stream()
                .map(UserInterest::getInterestType)
                .toList();

        OptionalProfile profile = optionalProfileRepository.findByUserId(userId).orElse(null);

        return new MeResponse(
                user.getId(),
                user.getNickname(),
                user.getInvestmentTendency(),
                user.getFinancialLevel(),
                interests,
                profile == null ? null :
                        new MeResponse.OptionalProfileDto(
                                profile.getSpendingPattern(),
                                profile.getCashRatio(),
                                profile.getHasHouseholdLedger(),
                                profile.getRegionCode(),
                                profile.getProfileImageUrl()
                        )
        );
    }

    // 닉네임 / 투자성향 / 금융지식 수정(부분 갱신)
    public MeResponse patchMe(Long userId, MePatchRequest req) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (req.getNickname() != null) {
            user.setNickname(req.getNickname());
        }
        if (req.getRiskType() != null) {
            user.setInvestmentTendency(req.getRiskType());
        }
        if (req.getKnowledgeLevel() != null) {
            user.setFinancialLevel(req.getKnowledgeLevel());
        }

        userRepository.save(user);
        return getMe(userId);
    }

    // 관심 키워드 (전체 교체)
    public void putInterests(Long userId, List<String> interests) {
        userInterestRepository.deleteByUserId(userId);

        List<UserInterest> list = interests.stream()
                .map(i -> new UserInterest(userId, i, i + " 관련 관심"))
                .toList();

        userInterestRepository.saveAll(list);
    }

    // 부가 정보 upsert
    public void putOptional(Long userId, OptionalProfilePutRequest req) {
        OptionalProfile profile = optionalProfileRepository.findByUserId(userId)
                .orElse(new OptionalProfile(userId));

        profile.update(
                req.getSpendingPattern(),
                req.getCashRatio(),
                req.getHasHouseholdLedger(),
                req.getRegionCode()
        );

        optionalProfileRepository.save(profile);
    }

    // 프로필 이미지 업로드 (optional_profile.profile_image_url)
    public String updateProfileImage(Long userId, MultipartFile imageFile) {
        if (imageFile.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        OptionalProfile profile = optionalProfileRepository.findByUserId(userId)
                .orElse(new OptionalProfile(userId));

        try {
            // 1) 베이스 디렉토리 + profile 서브폴더 조합 (절대경로)
            Path profileDir = Paths.get(uploadBaseDir, "profile");
            Files.createDirectories(profileDir); // 디렉토리가 없으면 생성

            // 2) 파일명 생성
            String originalName = imageFile.getOriginalFilename();
            String fileName = UUID.randomUUID() + "_" +
                    (originalName != null ? originalName : "profile.img");

            // 3) 최종 경로
            Path destPath = profileDir.resolve(fileName);

            // 4) 실제 파일 저장
            imageFile.transferTo(destPath);

            // 5) DB에는 URL 경로만 저장 (/uploads/... 기준)
            String url = "/uploads/profile/" + fileName;
            profile.setProfileImageUrl(url);
            optionalProfileRepository.save(profile);

            return url;
        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
}
