package com.finmate.backend.mypage.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "user_interest")
public class UserInterest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ERD: user_id BIGINT (FK)
    @Column(name = "user_id", nullable = false)
    private Long userId;

    // ERD: interest_type ENUM(...) → 문자열로 보관
    @Column(name = "interest_type", nullable = false, length = 50)
    private String interestType;

    // ERD: value VARCHAR(100) (예약어라 백틱)
    @Column(name = "`value`", length = 100)
    private String value;

    public UserInterest(Long userId, String interestType, String value) {
        this.userId = userId;
        this.interestType = interestType;
        this.value = value;
    }
}
