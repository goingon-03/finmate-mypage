package com.finmate.backend.mypage.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
public class MePatchRequest {
    private String nickname;        // ERD: user.nickname
    private String riskType;        // → user.investmentTendency
    private String knowledgeLevel;  // → user.financialLevel
}
