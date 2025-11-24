package lotto.service;

import lotto.dto.LottoRank;
import lotto.dto.LottoResultDto;
import lotto.dto.LottoTicketDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

@DisplayName("LottoService - 로또 티켓 발행 및 평가")
class LottoServiceTest {

    @Test
    @DisplayName("구매 금액만큼 로또 티켓을 발행한다")
    void issueTickets_createsCorrectNumberOfTickets() {
        // given
        int amount = 8000; // 8장

        // when
        List<LottoTicketDto> tickets = LottoService.issueTickets(amount);

        // then
        assertThat(tickets).hasSize(8);
        assertThat(tickets).allMatch(ticket -> ticket.getNumbers().size() == 6);
    }

    @Test
    @DisplayName("발행된 티켓들의 번호는 1-45 범위 내의 중복없는 6개 숫자이다")
    void issueTickets_generatesValidNumbers() {
        // given
        int amount = 5000; // 5장

        // when
        List<LottoTicketDto> tickets = LottoService.issueTickets(amount);

        // then
        for (LottoTicketDto ticket : tickets) {
            List<Integer> numbers = ticket.getNumbers();
            assertThat(numbers).hasSize(6);
            assertThat(numbers).doesNotHaveDuplicates();
            assertThat(numbers).allMatch(n -> n >= 1 && n <= 45);
        }
    }

    @Test
    @DisplayName("당첨 번호와 비교하여 등수별 통계와 수익률을 계산한다")
    void evaluateAndCalculateYield_calculatesCorrectStatisticsAndYield() {
        // given: 미리 알고 있는 번호로 티켓 생성
        List<LottoTicketDto> tickets = List.of(
                new LottoTicketDto(List.of(1, 2, 3, 4, 5, 6)),    // 1등: 6개 일치
                new LottoTicketDto(List.of(1, 2, 3, 4, 5, 7)),    // 2등: 5개 + 보너스
                new LottoTicketDto(List.of(1, 2, 3, 4, 5, 40)),   // 3등: 5개 일치
                new LottoTicketDto(List.of(1, 2, 3, 4, 40, 41)),  // 4등: 4개 일치
                new LottoTicketDto(List.of(1, 2, 3, 40, 41, 42)), // 5등: 3개 일치
                new LottoTicketDto(List.of(1, 40, 41, 42, 43, 44)) // 낙첨: 2개 이하
        );
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        int purchaseAmount = 6000; // 6장 구매

        // when
        LottoResultDto result = LottoService.evaluateAndCalculateYield(
                tickets, winningNumbers, bonusNumber, purchaseAmount
        );

        // then: 등수별 통계 확인
        Map<LottoRank, Integer> stats = result.getRankStatistics();
        assertThat(stats.get(LottoRank.FIRST)).isEqualTo(1);
        assertThat(stats.get(LottoRank.SECOND)).isEqualTo(1);
        assertThat(stats.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(stats.get(LottoRank.FOURTH)).isEqualTo(1);
        assertThat(stats.get(LottoRank.FIFTH)).isEqualTo(1);

        // 수익률 확인
        // 총 상금 = 2,000,000,000 + 30,000,000 + 1,500,000 + 50,000 + 5,000 = 2,031,555,000
        // 수익률 = 2,031,555,000 / 6,000 * 100 = 33,859,250%
        double expectedYield = 2_031_555_000.0 / 6000 * 100;
        assertThat(result.getYieldRate()).isEqualTo(expectedYield);
    }

    @Test
    @DisplayName("모두 낙첨인 경우 수익률은 0%이다")
    void evaluateAndCalculateYield_allMissReturnsZeroYield() {
        // given: 모두 낙첨 티켓
        List<LottoTicketDto> tickets = List.of(
                new LottoTicketDto(List.of(11, 12, 13, 14, 15, 16)),
                new LottoTicketDto(List.of(21, 22, 23, 24, 25, 26))
        );
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        int purchaseAmount = 2000;

        // when
        LottoResultDto result = LottoService.evaluateAndCalculateYield(
                tickets, winningNumbers, bonusNumber, purchaseAmount
        );

        // then
        assertThat(result.getYieldRate()).isEqualTo(0.0);
    }

    @Test
    @DisplayName("특정 등수만 당첨된 경우 정확한 수익률을 계산한다")
    void evaluateAndCalculateYield_specificRankOnlyCalculatesCorrectYield() {
        // given: 3등 1개, 5등 1개만 당첨
        List<LottoTicketDto> tickets = List.of(
                new LottoTicketDto(List.of(1, 2, 3, 4, 5, 40)),   // 3등: 5개 일치
                new LottoTicketDto(List.of(1, 2, 3, 40, 41, 42))  // 5등: 3개 일치
        );
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        int purchaseAmount = 2000; // 2장 구매

        // when
        LottoResultDto result = LottoService.evaluateAndCalculateYield(
                tickets, winningNumbers, bonusNumber, purchaseAmount
        );

        // then
        Map<LottoRank, Integer> stats = result.getRankStatistics();
        assertThat(stats.get(LottoRank.THIRD)).isEqualTo(1);
        assertThat(stats.get(LottoRank.FIFTH)).isEqualTo(1);

        // 총 상금 = 1,500,000 + 5,000 = 1,505,000
        // 수익률 = 1,505,000 / 2,000 * 100 = 75,250%
        assertThat(result.getYieldRate()).isEqualTo(75_250.0);
    }
}