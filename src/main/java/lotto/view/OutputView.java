package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoRules;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void askAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void askWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void askBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printPurchaseCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> tickets) {
        for (Lotto t : tickets) {
            System.out.println(t.getNumbers());
        }
        System.out.println();
    }

    public void printStatistics(Map<LottoRules, Integer> stats) {
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + stats.getOrDefault(LottoRules.FIFTH, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + stats.getOrDefault(LottoRules.FOURTH, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + stats.getOrDefault(LottoRules.THIRD, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + stats.getOrDefault(LottoRules.SECOND, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + stats.getOrDefault(LottoRules.FIRST, 0) + "개");
    }

    public void printYield(double yield) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }

    public void printError(String msg) {
        System.out.println(msg);
    }
}
