package com.firmbanking.telegram;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * 전문 서버 설정. readTimeout은 길이 헤더부터 본문 끝까지 요청 하나를 읽는 데 주는 전체 시간이다.
 * collectionDelay는 집금이체를 처리하기 전에 기다리는 시간이다. 부하 테스트에서 은행 응답 시간을 흉내 낸다.
 */
@ConfigurationProperties("telegram")
public record TelegramProperties(int port, Duration readTimeout, int threadPoolSize, Duration collectionDelay) {
}
