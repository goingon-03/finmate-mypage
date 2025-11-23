package com.finmate.backend.mypage.api;

import com.finmate.backend.mypage.application.MeService;     // ✅ 추가
import com.finmate.backend.mypage.dto.OptionalProfilePutRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {

    private final MeService meService;

    @PostMapping("/optional")
    public Map<String, String> postOptional(@RequestBody OptionalProfilePutRequest req) {
        Long userId = 1L;
        meService.putOptional(userId, req);
        return Map.of("message", "optional profile upserted");
    }
}
