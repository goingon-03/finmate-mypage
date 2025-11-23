package com.finmate.backend.mypage.api;

import com.finmate.backend.mypage.application.MeService;   // ✅ 서비스 import
import com.finmate.backend.mypage.dto.InterestsPutRequest;
import com.finmate.backend.mypage.dto.MePatchRequest;
import com.finmate.backend.mypage.dto.MeResponse;
import com.finmate.backend.mypage.dto.OptionalProfilePutRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/me")
public class MeController {

    private final MeService meService;

    // 내 정보 조회
    @GetMapping
    public MeResponse getMe() {
        Long userId = 1L; // JWT 연동 전 임시
        return meService.getMe(userId);
    }

    // 통합 PATCH (nickname, riskType, knowledgeLevel)
    @PatchMapping
    public MeResponse patchMe(@RequestBody MePatchRequest req) {
        Long userId = 1L;
        return meService.patchMe(userId, req);
    }

    // 닉네임만 수정
    @PatchMapping("/nickname")
    public MeResponse updateNickname(@RequestBody Map<String, String> body) {
        Long userId = 1L;
        MePatchRequest req = new MePatchRequest();
        req.setNickname(body.get("nickname"));
        return meService.patchMe(userId, req);
    }

    // 투자 성향 수정 (명세에 맞춰 snake_case 사용)
    @PatchMapping("/risk-profile")
    public Map<String, Object> updateRisk(@RequestBody Map<String, String> body) {
        Long userId = 1L;
        String riskProfile = body.get("risk_profile");

        MePatchRequest req = new MePatchRequest();
        req.setRiskType(riskProfile);
        meService.patchMe(userId, req);

        return Map.of(
                "message", "risk profile updated",
                "risk_profile", riskProfile
        );
    }

    // 금융 지식 수준 수정
    @PatchMapping("/knowledge-level")
    public Map<String, Object> updateKnowledge(@RequestBody Map<String, String> body) {
        Long userId = 1L;
        String knowledge = body.get("financial_knowledge");

        MePatchRequest req = new MePatchRequest();
        req.setKnowledgeLevel(knowledge);
        meService.patchMe(userId, req);

        return Map.of(
                "message", "knowledge level updated",
                "financial_knowledge", knowledge
        );
    }

    // 관심 키워드 전체 교체
    @PutMapping("/interests")
    public Map<String, String> putInterests(@RequestBody InterestsPutRequest req) {
        Long userId = 1L;
        meService.putInterests(userId, req.getInterests());
        return Map.of("message", "interests replaced");
    }

    // 선택 정보 upsert (PUT 버전, 필요하면 사용)
    @PutMapping("/optional-profile")
    public Map<String, String> putOptional(@RequestBody OptionalProfilePutRequest req) {
        Long userId = 1L;
        meService.putOptional(userId, req);
        return Map.of("message", "optional profile upserted");
    }

    // 프로필 이미지 업로드
    @PatchMapping("/profile-image")
    public Map<String, String> updateProfileImage(@RequestPart("image") MultipartFile imageFile) {
        Long userId = 1L;
        String url = meService.updateProfileImage(userId, imageFile);
        return Map.of(
                "message", "profile image updated",
                "imageUrl", url
        );
    }
}
