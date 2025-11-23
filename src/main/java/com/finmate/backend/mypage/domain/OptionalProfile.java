package com.finmate.backend.mypage.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@Table(name = "optional_profile")
public class OptionalProfile {

    @Id
    private Long userId; // 1:1 키

    @Column(length = 50)
    private String spendingPattern;          // 소비 패턴(자유 문자열)

    private Double cashRatio;                // 현금 비율 (0.0 ~ 1.0)

    private Boolean hasHouseholdLedger;      // 가계부 사용 여부

    @Column(length = 30)
    private String regionCode;               // 행정코드 등

    @Column(name = "profile_image_url", length = 255)
    private String profileImageUrl;          // 프로필 이미지 경로

    public OptionalProfile(Long userId) {
        this.userId = userId;
    }

    public void update(String spendingPattern, Double cashRatio,
                       Boolean hasHouseholdLedger, String regionCode) {
        this.spendingPattern = spendingPattern;
        this.cashRatio = cashRatio;
        this.hasHouseholdLedger = hasHouseholdLedger;
        this.regionCode = regionCode;
    }
}
