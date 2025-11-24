package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoJudge;
import lotto.domain.LottoRules;

import java.util.*;
import java.util.stream.IntStream;

import static lotto.common.LottoConsts.*;


// LottoService 는 비즈니스 로직(도메일 로직)을 담당하는 서비스 계층

// 로또 티켓을 발행
// 티켓 목록을 평가하고 둥수별 통계를 생성
// 통계, 구매 금액으로 수익률 계산

// I/O와 완전히 분리, 계산 및 규칙만 다루는 계층

public class LottoService {

    private LottoService() {
        // 인스턴스 생성 방지
    }

    // 구매 금액에 따른 롯토 티켓 발행 개수를 계산
    // 그 개수 만큼 랜덤 로또 티켓을 생성해서 반환
    // 🚩 Problem : Service returns domain objects
    public static List<Lotto> issueTickets(int amount) {
        int count = amount / TICKET_PRICE;

        return IntStream.range(0, count)
                .mapToObj(i -> generateRandomTicket())
                .toList();
    }

    // 로또 티켓 한장을 랜덤으로 생성
    private static Lotto generateRandomTicket() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN, MAX, REQUIRED_SIZE);
        return new Lotto(numbers);
    }

    // 발행된 로또 티켓 목록과 LottoJudge(당첨 번호, 보너스 번호)를 받아 각 티켓의 등수 계산
    // 등수별 개수를 집계해서 통계를 만든다
    public static Map<LottoRules, Integer> evaluate(List<Lotto> tickets, LottoJudge judge) {
        Map<LottoRules, Integer> stats = new EnumMap<>(LottoRules.class);

        for (Lotto t : tickets) {
            LottoRules rank = judge.judge(t);
            stats.put(rank, stats.getOrDefault(rank, 0) + 1);
        }

        return stats;
    }

    public static double calculateYield(Map<LottoRules, Integer> stats, int amount) {
        long total = 0;

        for (Map.Entry<LottoRules, Integer> e : stats.entrySet()) {
            total += e.getKey().prize() * e.getValue();
        }

        return total * 100.0 / amount;
    }
}
