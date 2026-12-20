# firmbanking-mock

[repayment-backend](https://github.com/Loan-Repayment-System/repayment-backend)(캐피탈 서버)가 이체할 때 호출하는 Mock 펌뱅킹 서버입니다.

## 역할

실제 펌뱅킹은 기업 시스템 → VAN/금융망 → 은행 대외계 → 은행 계정계를 거칩니다.
이 서버는 VAN부터 계정계까지를 하나로 합친 것으로, 고정길이 전문을 받아 자체 계좌 DB에서 이체를 처리하고 결과 전문을 돌려줍니다.

```
repayment-backend ──(전문)──▶ firmbanking-mock (계좌 DB 포함)
```

전문 규격은 [헥토파이낸셜 실시간 펌뱅킹](https://developers.hectofinancial.co.kr/docs/firm-banking/00-overview)을 참고합니다.

## 해결한 문제: 동시 이체 시 갱신 손실 방지

같은 계좌를 바꾸는 이체를 잔액 조회부터 커밋까지 비관적 락으로 순차 처리합니다. 잠금 방식 5가지를 부하 테스트로 비교해 골랐고, 데드락은 잠금 순서를 고정해 막았습니다.

| 포트폴리오 섹션 | PR |
|---|---|
| 개선 전 구조 | [#65 동시 지급 시 출금이 사라지는 문제 재현](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/65)<br>[#67 동시 집금 시 잔액보다 많이 출금되는 문제 재현](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/67) |
| 해결 방법 선택: 선택한 방법 | [#75 비관적 락 적용](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/75) |
| 해결 방법 선택: 비교용 | [#69 synchronized 적용](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/69) · [#71 되돌리기](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/71)<br>[#73 낙관적 락 적용](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/73)<br>[#77 조건부 UPDATE 적용](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/77)<br>[#79 Named Lock 적용](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/79) |
| 해결 방법 선택: 부하 테스트 | [#44 부하 측정용 앱 Docker 배포 설정](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/44)<br>[#46 계좌 동시성 비교용 k6 스크립트](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/46)<br>[#48 부하 측정용 AWS 환경 생성·삭제 스크립트](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/48)<br>[#81 계좌 동시성 부하 테스트를 새 구조에 맞게 수정](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/81) |
| 적용 후 문제: 데드락<br>검증 | [#83 계좌 잠금 순서를 (은행코드, 계좌번호) 오름차순으로 고정](https://github.com/Loan-Repayment-System/firmbanking-mock/pull/83) |
