package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.dto.LottoRank;
import lotto.dto.LottoTicketDto;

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

    public void printLottos(List<LottoTicketDto> tickets) {
        for (LottoTicketDto t : tickets) {
            System.out.println(t.getNumbers());
        }
        System.out.println();
    }

    public void printStatistics(Map<LottoRank, Integer> rankStats) {
        System.out.println("당첨 통계");
        System.out.println("---");

        // Type-safe enum 사용 - 컴파일 타임 체크, IDE 자동완성 지원
        System.out.println("3개 일치 (5,000원) - " + rankStats.getOrDefault(LottoRank.FIFTH, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + rankStats.getOrDefault(LottoRank.FOURTH, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + rankStats.getOrDefault(LottoRank.THIRD, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + rankStats.getOrDefault(LottoRank.SECOND, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + rankStats.getOrDefault(LottoRank.FIRST, 0) + "개");
    }

    public void printYield(double yield) {
        System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
    }

    public void printError(String msg) {
        System.out.println(msg);
    }
}