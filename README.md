# java-lotto-precourse

**우아한테크코스 프리코스 3주차 미션 (+ 4 주차 오픈 미션 리팩토링) – 로또**

---

## 프로젝트 소개

우아한테크코스 프리코스 3주차 과제 "로또" 구현 프로젝트입니다.
4주차 오픈 미션을 통해 입력/출력 로직과 도메인 로직을 명확히 분리하고, **계층형 아키텍처와 DTO 패턴**을 적용하여 테스트 가능하고 유지보수하기 쉬운 구조로 설계하였습니다.

---

## 프로젝트 구조

```
src/main/java/lotto
├── Application.java              # 프로그램 진입점
│
├── controller/
│   └── LottoController.java      # 전체 흐름 제어
│
├── service/
│   └── LottoService.java         # 비즈니스 로직 처리
│
├── domain/
│   ├── Lotto.java                # 로또 번호 도메인 모델
│   ├── LottoJudge.java           # 당첨 판정 로직
│   └── LottoRules.java           # 등수/상금 규칙
│
├── dto/
│   ├── LottoTicketDto.java       # 티켓 데이터 전송
│   ├── LottoResultDto.java       # 결과 데이터 전송
│   └── LottoRank.java            # 등수 표현 (DTO용)
│
├── view/
│   ├── InputView.java            # 사용자 입력
│   └── OutputView.java           # 결과 출력
│
├── parser/
│   └── LottoParser.java          # 입력 파싱 및 검증
│
├── validator/
│   └── LottoValidator.java       # 도메인 유효성 검증
│
└── common/
    ├── LottoConsts.java          # 상수 정의
    └── LottoErrorMessage.java    # 에러 메시지
```

---

## 아키텍처 특징

### Layered Architecture + DTO Pattern
```
Controller ↔ Service (DTOs) ↔ Domain
    ↓
  View
```

- **Controller**: 흐름 제어만 담당, Domain 객체에 직접 접근하지 않음
- **Service**: 비즈니스 로직 처리 및 Domain ↔ DTO 변환
- **Domain**: 순수 비즈니스 규칙 및 유효성 검증
- **DTO**: 계층 간 데이터 전송, Domain 노출 방지

### 핵심 설계 원칙
- 계층 간 명확한 책임 분리
- Domain 로직의 완전한 캡슐화
- 불변 객체 사용 (`List.copyOf()`)
- 테스트 가능한 구조

---

## 실행 방법

```bash
./gradlew clean build
./gradlew run
```

---

## 주요 기능

### 1. 로또 구매
- 구입 금액 입력 (1,000원 단위)
- 자동으로 로또 번호 생성 (1~45 범위, 중복 없는 6개)

### 2. 당첨 확인
- 당첨 번호 6개 입력
- 보너스 번호 1개 입력
- 등수별 당첨 개수 집계

### 3. 수익률 계산
- 총 상금 ÷ 구입 금액 × 100
- 소수점 둘째 자리에서 반올림

### 당첨 기준

| 등수 | 조건 | 상금 |
|-----|------|------|
| 1등 | 6개 일치 | 2,000,000,000원 |
| 2등 | 5개 + 보너스 | 30,000,000원 |
| 3등 | 5개 일치 | 1,500,000원 |
| 4등 | 4개 일치 | 50,000원 |
| 5등 | 3개 일치 | 5,000원 |

---

## 테스트 전략

### 단위 테스트
- **Domain**: `LottoTest`, `LottoJudgeTest` - 비즈니스 로직 검증
- **Service**: `LottoServiceTest` - 서비스 계층 로직 검증
- **Parser**: `LottoParserTest` - 입력 파싱 및 유효성 검증
- **Validator**: `LottoValidatorTest` - 도메인 규칙 검증

### 통합 테스트
- **ApplicationTest**: 전체 시나리오 및 예외 처리 검증

> 프리코스 요구사항에 따라 도메인 로직 중심의 테스트 작성

---

## 예외 처리

모든 유효성 오류는 **`[ERROR]`로 시작하는 `IllegalArgumentException`** 발생

**예시:**
- `[ERROR] 로또 번호는 1부터 45 사이여야 합니다.`
- `[ERROR] 로또 번호는 중복될 수 없습니다.`
- `[ERROR] 구매 금액은 1,000원 단위여야 합니다.`

---

## 구현 시 중점 사항

- ✅ 계층형 아키텍처로 관심사 분리
- ✅ DTO 패턴으로 Domain 캡슐화
- ✅ 도메인 로직의 완전한 테스트 커버리지
- ✅ 불변 객체로 안정성 확보
- ✅ 단일 책임 원칙(SRP) 준수
- ✅ Indent depth 2 이하 유지
- ✅ else, switch/case 미사용

---

## 리팩토링 이력

### 4 주차 오픈 미션 때 리팩토링 하면서 DTO 패턴 도입 (2025-11-24)
- Controller가 Domain 객체에 직접 접근하던 구조 개선
- Service 계층에서 Domain ↔ DTO 변환 처리
- 계층 간 명확한 경계 설정으로 유지보수성 향상

**변경 사항:**
- `dto` 패키지 신설: `LottoTicketDto`, `LottoResultDto`, `LottoRank`
- `LottoService`: DTO 반환 및 도메인 로직 캡슐화
- `LottoController`: Service와 DTO로만 통신
- `OutputView`: Domain enum 대신 DTO enum 사용

---

## 기술 스택

- Java 21
- JUnit 5
- AssertJ
- Gradle