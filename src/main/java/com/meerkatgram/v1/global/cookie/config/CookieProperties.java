package com.meerkatgram.v1.global.cookie.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * `application.yaml` 의 `cookie` 설정을 바인딩 하기 위한 것
 * @param secure HTTPS 에서만 쿠키를 전송할지 여부
 * @param refreshTokenName 리프레시 토큰 쿠키의 이름
 */
@ConfigurationProperties(prefix = "cookie")
public record CookieProperties(
    boolean secure,
    String refreshTokenName
) {}
