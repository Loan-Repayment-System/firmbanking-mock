# firmbanking-mock

[repayment-backend](https://github.com/Loan-Repayment-System/repayment-backend)(캐피탈 서버)가 이체할 때 호출하는 Mock 펌뱅킹 서버입니다.

## 역할

실제 펌뱅킹은 기업 시스템 → VAN/금융망 → 은행 대외계 → 은행 계정계를 거칩니다.
이 서버는 VAN부터 계정계까지를 하나로 합친 것으로, 고정길이 전문을 받아 자체 계좌 DB에서 이체를 처리하고 결과 전문을 돌려줍니다.

```
repayment-backend ──(전문)──▶ firmbanking-mock (계좌 DB 포함)
```

전문 규격은 [헥토파이낸셜 실시간 펌뱅킹](https://developers.hectofinancial.co.kr/docs/firm-banking/00-overview)을 참고합니다.

## 제공 기능

| 전문 | 구분코드 / 업무구분 | 하는 일 |
|---|---|---|
| 지급이체 | 2000 / 100 | 업체 계좌에서 고객 계좌로 이체 |
| 집금이체 | 2000 / 200 | 고객 계좌에서 업체 계좌로 출금 |
| 수납출금계좌 등록 | 2000 / 550 | 고객 계좌의 출금 동의 신규 등록·해지 |
| 계좌성명 조회 | 6000 / 100 | 계좌의 예금주 이름 조회 |
| 이체결과조회 | 7000 / 100 | 원거래의 처리 결과 조회 |
