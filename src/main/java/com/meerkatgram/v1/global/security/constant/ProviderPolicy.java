package com.meerkatgram.v1.global.security.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 회원의 가입 경로
 */
@Getter
@RequiredArgsConstructor
public enum ProviderPolicy {
    NONE("NONE"),
    KAKAO("KAKAO"),
    GOOGLE("GOOGLE")
    ;
    
    private final String provider;
    
    // @RequiredArgsConstructor 덕에 자동으로 생성자가 만들어지기에 생략 가능
    // ProviderPolicy(String provider) {
    //     this.provider = provider;
    // }
}
