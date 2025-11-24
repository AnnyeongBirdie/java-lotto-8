package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.LottoJudge;
import lotto.domain.LottoRules;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

@DisplayName("LottoService - 집계/수익률 계산 (flat)")
class LottoServiceTest {

    private Lotto lotto(Integer... nums) {
        return new Lotto(List.of(nums));
    }

    @Test
    @DisplayName("evaluate: 여러 티켓에 대해 등수 카운트를 정확히 집계한다")
    void evaluate_counts_ranks() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);

        List<Lotto> tickets = List.of(
                lotto(1,2,3,4,5,6),    // FIRST
                lotto(1,2,3,4,5,7),    // SECOND
                lotto(1,2,3,4,5,40),   // THIRD
                lotto(1,2,3,4,40,41),  // FOURTH
                lotto(1,2,3,40,41,42), // FIFTH
                lotto(1,40,41,42,43,44) // MISS
        );

        Map<LottoRules, Integer> stats = LottoService.evaluate(tickets, judge);

        assertThat(stats.get(LottoRules.FIRST)).isEqualTo(1);
        assertThat(stats.get(LottoRules.SECOND)).isEqualTo(1);
        assertThat(stats.get(LottoRules.THIRD)).isEqualTo(1);
        assertThat(stats.get(LottoRules.FOURTH)).isEqualTo(1);
        assertThat(stats.get(LottoRules.FIFTH)).isEqualTo(1);
        assertThat(stats.get(LottoRules.MISS)).isEqualTo(1);
    }

    @Test
    @DisplayName("calculateYield: 총 상금과 구입 금액으로 수익률(%)을 계산한다")
    void calculate_yield() {
        int amount = 2_000; // 2장 구매

        Map<LottoRules, Integer> stats = new EnumMap<>(LottoRules.class);
        stats.put(LottoRules.THIRD, 1);  // 1,500,000
        stats.put(LottoRules.FIFTH, 1);  // 5,000

        double yield = LottoService.calculateYield(stats, amount);

        // 총 상금 = 1,505,000 → 1,505,000 / 2,000 * 100 = 75,250.0%
        assertThat(yield).isEqualTo(75_250.0);
    }

    @DisplayName("구매 금액만큼 로또 티켓을 발행한다")
    @Test
    void issueTickets_createsTicketsByAmount() {
        int amount = 8000; // 8장
        List<Lotto> tickets = LottoService.issueTickets(amount);

        assertThat(tickets).hasSize(8);
    }
}
