package com.finmate.backend.mypage.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor
@Table(name = "`user`") // 예약어 회피
public class User {

    @Id
    private Long id; // 회원 파트 전략 따라가며, 여기선 외부 생성 가정

    @Column(name = "user_id", length = 50)
    private String userLoginId;              // ERD: user_id

    @Column(length = 255)
    private String password;

    @Column(nullable = false, length = 50)
    private String nickname;

    private Integer age;

    @Column(length = 30)
    private String gender;                   // ERD: ENUM(...) → 문자열로 보관

    @Column(name = "financial_level", length = 30)
    private String financialLevel;           // = DTO.knowledgeLevel

    @Column(length = 255)
    private String job;

    @Column(name = "monthly_income_range", length = 255)
    private String monthlyIncomeRange;

    @Column(name = "financial_goal", length = 30)
    private String financialGoal;            // ERD: ENUM(...)

    @Column(name = "investment_tendency", length = 30)
    private String investmentTendency;       // = DTO.riskType

    @Column(name = "is_deleted")
    private Boolean isDeleted = Boolean.FALSE;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public User(Long id, String nickname, String investmentTendency, String financialLevel) {
        this.id = id;
        this.nickname = nickname;
        this.investmentTendency = investmentTendency;
        this.financialLevel = financialLevel;
    }
}
