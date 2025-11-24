package lotto.controller;

import lotto.parser.LottoParser;
import lotto.service.LottoService;
import lotto.domain.Lotto;
import lotto.domain.LottoJudge;
import lotto.domain.LottoRules;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

// LottoController 는 MVC 구조 중 흐름을 제어하는 Controller 역할을 한다
// View 와 Model 사이를 연결 한다
// 계산/검증 로직은 직접하지 않고 다른 곳에 위임 한다
// 예외는 view 로 보여주고 필요시 입력을 재시도 한다
public class LottoController {

    private final InputView input;
    private final OutputView output;

    public LottoController(InputView input, OutputView output) {
        this.input = input;
        this.output = output;
    }

    /**
     * 프로그램의 전체 실행 흐름.
     * 1. 구매 금액 입력
     * 2. 로또 티켓 발급
     * 3. 발급 결과 출력
     * 4. 당첨 번호 입력
     * 5. 보너스 번호 입력
     * 6. 평가
     * 7. 수익률 계산
     * 8. 최종 결과 출력
     */

    public void run() {
        // 1. 구매 금액 입력
        int amount = readAmount();

        //2. 로또 티켓 발급
        List<Lotto> tickets = issueTickets(amount);

        //3. 발급 결과 출력
        output.printPurchaseCount(tickets.size()); // 🚩 Problem : controller passes List<Lotto> directly to view
        output.printLottos(tickets);

        //4. 당첨 번호 입력
        List<Integer> winningNumbers = readWinningNumbers();

        //5. 보너스 번호 입력
        int bonusNumber = readBonusNumber(winningNumbers);

        // 6. Judge 생성 후 평가
        LottoJudge judge = new LottoJudge(winningNumbers, bonusNumber);
        Map<LottoRules, Integer> stats = LottoService.evaluate(tickets, judge); // 🚩 Problem : Domain enum exposed to controller


        // 7. 수익률 계산

        double yield = LottoService.calculateYield(stats, amount);

        // 8. 최종 결과 출력
        printResult(stats, yield);
    }

    // --------------------------------------------------------
    //                  입력 단계 관련 메서드
    // --------------------------------------------------------

    // 입력 재시도 루푸 구조로 통일 : while(true) + try/catch + view

    // 구입 금액 입력 -> 파싱 -> 검증
    private int readAmount() {
        while (true) {
            try {
                output.askAmount();
                return LottoParser.parsePurchaseAmount(input.readLine());
            } catch (IllegalArgumentException e) {
                output.printError(e.getMessage());
            }
        }
    }


    // 당첨 번호 입력 -> 파싱 -> 검증
    private List<Integer> readWinningNumbers() {
        while (true) {
            try {
                output.askWinningNumbers();
                return LottoParser.parseWinningNumbers(input.readLine());
            } catch (IllegalArgumentException e) {
                output.printError(e.getMessage());
            }
        }
    }


    // 보너스 번호 입력 -> 파싱 -> 검증
    private int readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                output.askBonusNumber();
                return LottoParser.parseBonusNumber(input.readLine(), winningNumbers);
            } catch (IllegalArgumentException e) {
                output.printError(e.getMessage());
            }
        }
    }

    // --------------------------------------------------------
    //                  모델/서비스 호출
    // --------------------------------------------------------

    // LottoService 에 위임해서 구매 금액에 따라 발행할 로또 티켓 개수를 계산하고 그 수만큼 램덤으로 로또를 생성해 반환
    private List<Lotto> issueTickets(int purchaseAmount) {
        return LottoService.issueTickets(purchaseAmount);
    }

    // --------------------------------------------------------
    //                  출력
    // --------------------------------------------------------

    // 최종 당첨 통계, 수익율을 출력한다
    private void printResult(Map<LottoRules, Integer> stats, double yield) {
        output.printStatistics(stats);
        output.printYield(yield);
    }
}
