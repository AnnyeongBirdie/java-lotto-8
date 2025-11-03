package lotto;

import lotto.model.Lotto;
import lotto.model.LottoJudge;
import lotto.model.LottoRules;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

import static lotto.model.LottoConsts.*;

public class LottoService {

    public static List<Lotto> issueTickets(int amount) {
        int count = amount / TICKET_PRICE;

        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> nums = new ArrayList<>(Randoms.pickUniqueNumbersInRange(MIN, MAX, REQUIRED_SIZE));
            Collections.sort(nums);
            list.add(new Lotto(nums));
        }
        return list;
    }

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
