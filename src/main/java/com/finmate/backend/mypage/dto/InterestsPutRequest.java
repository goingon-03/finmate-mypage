package com.finmate.backend.mypage.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

@Getter
@NoArgsConstructor
public class InterestsPutRequest {
    private List<String> interests; // interest_type 리스트
}
