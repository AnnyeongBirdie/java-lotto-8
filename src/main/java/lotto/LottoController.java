package lotto;

import lotto.model.Lotto;
import lotto.model.LottoJudge;
import lotto.model.LottoRules;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class LottoController {

    private final InputView input;
    private final OutputView output;

    public LottoController(InputView input, OutputView output) {
        this.input = input;
        this.output = output;
    }

    public void run() {
        int amount = readAmount();
        List<Lotto> tickets = LottoService.issueTickets(amount);

        output.printPurchaseCount(tickets.size());
        output.printLottos(tickets);

        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);

        LottoJudge judge = new LottoJudge(winningNumbers, bonusNumber);
        Map<LottoRules, Integer> stats = LottoService.evaluate(tickets, judge);

        output.printStatistics(stats);
        output.printYield(LottoService.calculateYield(stats, amount));
    }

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
}
