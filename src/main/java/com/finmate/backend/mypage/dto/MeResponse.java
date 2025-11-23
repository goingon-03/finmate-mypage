package com.finmate.backend.mypage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MeResponse {
    private Long userId;
    private String nickname;
    private String riskType;        // = user.investmentTendency
    private String knowledgeLevel;  // = user.financialLevel
    private List<String> interests;
    private OptionalProfileDto optionalProfile;

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OptionalProfileDto {
        private String spendingPattern;
        private Double cashRatio;
        private Boolean hasHouseholdLedger;
        private String regionCode;
        private String profileImageUrl;
    }
}
