# java-lotto-precourse

**우아한테크코스 프리코스 3주차 미션 – 로또**

---

## 프로젝트 소개 (Project Overview)

> 우아한테크코스 프리코스 3주차 과제 “로또” 구현 프로젝트입니다.  
> 캠프에서 제공한 미션 요구사항에 따라 **입력/출력 로직과 도메인 로직을 명확히 분리**하고,  
> 테스트 중심의 도메인 개발을 목표로 하였습니다.

---

## 프로젝트 구조 (Project Structure)

````
src/main/java/lotto
├─ Application.java # 프로그램 실행 엔트리 포인트
├─ LottoController.java # 전체 흐름 제어
│
├─ model
│ ├─ Lotto.java # 로또 한 장 도메인 (유효성 검증 + 불변성)
│ ├─ LottoJudge.java # 당첨 번호/보너스 번호 검증 및 등수 판정
│ ├─ LottoRules.java # 등수 및 상금 Enum
│ └─ LottoConsts.java # 상수(범위, 가격 등)
│
├─ view
│ ├─ InputView.java # 모든 사용자 입력 처리
│ └─ OutputView.java # 모든 결과 출력 처리
│
├─ LottoService.java # 통계/수익률 계산
└─ LottoParser.java # 문자열 파싱 및 입력 유효성 검증
````
**MVC 스타일 구조로 구성**  
**Application은 최소 역할(흐름 시작)만 수행**  
**도메인 로직은 model 패키지에서만 처리**

---

## 시작하기 (Getting Started)

### 레포지토리 클론 (Clone Repository)

```bash
git clone https://github.com/<your-username>/java-lotto-8.git
cd java-lotto-8
```

### 실행 하기 (run)

```bash
./gradlew clean build
./gradlew run
```
---

## 기능 구현 목록 (Implementation Details)

### 1. 로또 생성 및 유효성 검증
- 로또 번호는 **1~45 범위의 정수 6개**
- 중복 불가
- null 불가
- 개수 부족/초과 불가
- 모든 예외는 **`[ERROR]`로 시작하는 IllegalArgumentException**으로 처리
- Lotto 객체는 `List.copyOf()`를 사용하여 **완전한 불변성** 보장

### 2. 당첨 번호 및 보너스 번호 처리
- 당첨 번호(6개 List) 입력
- 보너스 번호 입력
- 보너스 번호는 당첨 번호와 중복될 수 없음
- 범위, 중복, null 모두 검증

### 3. 등수 판정 (LottoJudge)
- 당첨 번호와 일치한 개수 + 보너스 번호 여부로 등수 판단
- LottoRules(Enum) 기반:

| 등수 | 조건 | 상금 |
|-----|------|------|
| 1등 | 6개 일치 | 2,000,000,000 |
| 2등 | 5개 + 보너스 | 30,000,000 |
| 3등 | 5개 | 1,500,000 |
| 4등 | 4개 | 50,000 |
| 5등 | 3개 | 5,000 |
| 꽝 | 그 외 | 0 |

### 4. 로또 구매 및 결과 집계 (LottoService)
- 구입 금액에 따라 발행 개수 계산 (1장 = 1,000원)
- 모든 로또 티켓 결과 집계
- 등수별 개수 Map 반환
- 총 수익률(%) 계산
  - 소수점 둘째 자리에서 반올림

### 5. 문자열 입력 파싱 (LottoParser)
- “1,2,3,4,5,6” 형식 파싱
- 공백 제거
- 숫자 변환 실패 시 예외 처리
- null/빈 문자열 검증

### 6. 출력 기능 (OutputView)
- 발행한 로또 목록 출력
- 등수별 당첨 개수 출력
- 총 수익률 출력
- 예외 메시지는 **[ERROR]로 시작하여 즉시 재입력 요청**

### 7. 프로그램 전체 흐름 (LottoController)
1. 구입 금액 입력
2. 로또 생성
3. 당첨 번호 입력
4. 보너스 번호 입력
5. 등수 계산
6. 결과 출력

## 테스트 전략 (Test Overview)

프리코스 요구사항:

> **UI(Console, Randoms) 로직은 테스트에서 제외한다.**  
> **도메인 로직 중심의 단위 테스트 작성 필수.**

### 구현한 테스트 목록

- `LottoTest`
  - 번호 개수·범위·중복·null 검증
  - 불변성(getNumbers) 검증

- `LottoJudgeTest`
  - 각 등수(FIRST~MISS) 판정 테스트
  - 당첨 번호/보너스 번호 유효성 테스트

- `LottoServiceTest`
  - 등수별 집계 테스트
  - 수익률 계산 테스트

### ApplicationTest
- 프리코스 요구사항에 따라  
  **UI 기반 테스트이므로 @Disabled 처리**  
  (입력 대기 및 Random 값으로 인해 자동 평가 시스템에서 오류 발생 가능)

---

## 예외 메시지 정책

- 모든 도메인 유효성 오류는 **IllegalArgumentException**
- **메시지는 반드시 `[ERROR]`로 시작**
- 핵심 원인(중복, 범위 등)은 메시지에 포함

예:

> [ERROR] 로또 번호는 1부터 45 사이여야 합니다.

> [ERROR] 로또 번호는 중복될 수 없습니다.

## 구현 시 고려한 점

- 도메인 로직을 model로 완전히 분리 (SRP 준수)
- InputView/OutputView는 순수 UI 역할만 수행
- Application은 흐름 시작/예외 캐치 역할만 수행
- Controller는 입력 → 처리 → 출력의 연결만 담당
- 로또 번호와 모든 당첨 관련 상태는 불변성 유지
- 메서드는 단일 책임(single responsibility) 원칙 적용
- indent depth 2 이하 유지
- else, switch/case 사용하지 않음