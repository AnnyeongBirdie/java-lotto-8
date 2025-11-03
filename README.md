# java-lotto-precourse

**우아한테크코스 프리코스 3주차 미션 – 로또**

---

## 프로젝트 소개 (Project Overview)

---

## 프로젝트 구조 (Project Structure)

````
src/main/java/lotto
 ├─ Application.java
 ├─ LottoController.java
 │
 ├─ model
 │   ├─ Lotto.java
 │   ├─ LottoJudge.java
 │   ├─ LottoRules.java
 │   └─ LottoConsts.java
 │
 ├─ view
 │   ├─ InputView.java
 │   └─ OutputView.java
 │
 ├─ LottoService.java
 └─ LottoParser.java
````


---

## 기능 구현 목록 (Implementation Details)

### 기능 구현 목록 (초안)
* **로또 번호 입력 및 유효성 검사**
  * 로또 번호는 6개여야 한다. 
  * 모든 번호는 1 이상 45 이하의 숫자여야 한다. 
  * 중복된 번호가 없어야 한다. 
  * 유효하지 않은 입력에 대해 적절한 예외 메시지를 출력한다. 
  * 로또 번호를 Lotto 객체로 생성한다.

* **Lotto 객체 구조 및 동작**
  * Lotto 객체는 6개의 숫자를 불변 리스트로 보관한다. 
  * Lotto.getPrice()를 통해 1장의 가격(1000원)을 조회할 수 있다. 
  * 로또 객체 내부에 당첨 번호 일치 개수, 보너스 번호 일치 여부, 배당금(payout) 을 저장한다. 
  * 각 필드를 조회할 수 있는 getter 메서드를 제공한다.

* **당첨 번호 및 보너스 번호 처리**
  * 로또 당첨 번호(List<Integer>)와 보너스 번호(Integer)를 입력받는다. 
  * 입력값이 적절한 형식인지 검사한다. (중복 여부, 범위 등)
  * 보너스 번호가 당첨 번호와 중복되지 않는지 확인한다.

* **로또 번호 비교 및 결과 계산**
  * Lotto.checkNumbers()를 통해:
  * 당첨 번호와 일치하는 개수를 계산하여 matchedWinningNumber에 저장한다. 
  * 보너스 번호 일치 여부를 판단하여 matchedBonusNumber에 저장한다. 
  * 해당 로또 티켓의 결과에 따라 배당금(payout) 을 계산하여 저장한다. 
  * 등수(1등~5등)를 계산하는 로직을 구현한다. 
  * 모든 로또 티켓들의 결과를 합산하여 전체 수익률을 계산한다.

* **출력 기능**
  * 사용자가 구매한 로또 번호들을 출력한다. 
  * 당첨 통계(등수별 당첨 개수)를 출력한다. 
  * 최종 수익률을 소수점 둘째 자리까지 출력한다. 
  * 예외 발생 시 에러 메시지를 출력한다.

* **프로그램 흐름 (전체)**
  * 구매 금액 입력 → 구매 가능한 로또 개수 계산 
  * 각 로또 번호 생성 후 저장 
  * 사용자에게 당첨 번호, 보너스 번호를 입력받음 
  * 모든 로또 티켓에 대해 당첨 여부 계산 
  * 결과 출력

---