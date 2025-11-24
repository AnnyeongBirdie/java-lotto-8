package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoJudge;
import lotto.domain.LottoRules;
import lotto.dto.LottoRank;
import lotto.dto.LottoResultDto;
import lotto.dto.LottoTicketDto;

import java.util.*;
import java.util.stream.IntStream;

import static lotto.common.LottoConsts.*;


// LottoService 는 비즈니스 로직(도메인 로직)을 담당하는 서비스 계층

// 로또 티켓을 발행
// 티켓 목록을 평가하고 등수별 통계를 생성
// 통계, 구매 금액으로 수익률 계산

// I/O와 완전히 분리, 계산 및 규칙만 다루는 계층
// 도메인 객체를 직접 반환하지 않고 DTO로 변환하여 반환

public class LottoService {

    private LottoService() {
        // 인스턴스 생성 방지
    }

    // 구매 금액에 따른 로또 티켓 발행 개수를 계산
    // 그 개수 만큼 랜덤 로또 티켓을 생성해서 DTO로 변환하여 반환
    public static List<LottoTicketDto> issueTickets(int amount) {
        int count = amount / TICKET_PRICE;

        List<Lotto> tickets = IntStream.range(0, count)
                .mapToObj(i -> generateRandomTicket())
                .toList();

        return convertToTicketDtos(tickets);
    }

    // 로또 티켓 한장을 랜덤으로 생성
    private static Lotto generateRandomTicket() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN, MAX, REQUIRED_SIZE);
        return new Lotto(numbers);
    }

    // 발행된 로또 티켓들과 당첨 번호, 보너스 번호를 받아서
    // 평가 결과와 수익률을 계산하여 DTO로 반환
    public static LottoResultDto evaluateAndCalculateYield(
            List<LottoTicketDto> ticketDtos,
            List<Integer> winningNumbers,
            int bonusNumber,
            int purchaseAmount
    ) {
        // DTO -> Domain 변환
        List<Lotto> tickets = convertToLottos(ticketDtos);

        // 도메인 로직 수행
        LottoJudge judge = new LottoJudge(winningNumbers, bonusNumber);
        Map<LottoRules, Integer> stats = evaluate(tickets, judge);
        double yieldRate = calculateYield(stats, purchaseAmount);

        // Domain -> DTO 변환
        Map<LottoRank, Integer> rankStats = convertToRankStatistics(stats);

        return new LottoResultDto(rankStats, yieldRate);
    }

    // 내부 도메인 로직: 각 티켓의 등수 계산 및 집계
    private static Map<LottoRules, Integer> evaluate(List<Lotto> tickets, LottoJudge judge) {
        Map<LottoRules, Integer> stats = new EnumMap<>(LottoRules.class);

        for (Lotto t : tickets) {
            LottoRules rank = judge.judge(t);
            stats.put(rank, stats.getOrDefault(rank, 0) + 1);
        }

        return stats;
    }

    // 내부 도메인 로직: 수익률 계산
    private static double calculateYield(Map<LottoRules, Integer> stats, int amount) {
        long total = 0;

        for (Map.Entry<LottoRules, Integer> e : stats.entrySet()) {
            total += e.getKey().prize() * e.getValue();
        }

        return total * 100.0 / amount;
    }

    // --------------------------------------------------------
    //                  변환 메서드 (Domain <-> DTO)
    // --------------------------------------------------------

    // Domain List<Lotto> -> DTO List<LottoTicketDto>
    private static List<LottoTicketDto> convertToTicketDtos(List<Lotto> tickets) {
        return tickets.stream()
                .map(lotto -> new LottoTicketDto(lotto.getNumbers()))
                .toList();
    }

    // DTO List<LottoTicketDto> -> Domain List<Lotto>
    private static List<Lotto> convertToLottos(List<LottoTicketDto> ticketDtos) {
        return ticketDtos.stream()
                .map(dto -> new Lotto(dto.getNumbers()))
                .toList();
    }

    // Domain Map<LottoRules, Integer> -> DTO Map<LottoRank, Integer>
    private static Map<LottoRank, Integer> convertToRankStatistics(Map<LottoRules, Integer> stats) {
        Map<LottoRank, Integer> rankStats = new EnumMap<>(LottoRank.class);

        // LottoRules (Domain) -> LottoRank (DTO)
        for (Map.Entry<LottoRules, Integer> entry : stats.entrySet()) {
            LottoRank rank = switch (entry.getKey()) {
                case FIRST -> LottoRank.FIRST;
                case SECOND -> LottoRank.SECOND;
                case THIRD -> LottoRank.THIRD;
                case FOURTH -> LottoRank.FOURTH;
                case FIFTH -> LottoRank.FIFTH;
                case MISS -> LottoRank.MISS;
            };
            rankStats.put(rank, entry.getValue());
        }

        return rankStats;
    }
}