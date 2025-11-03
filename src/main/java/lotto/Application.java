package lotto;

import static lotto.LottoConsts.*;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Application {

    public static void main(String[] args) {
        int amount = readAmount();
        List<Lotto> tickets = issueTickets(amount);
        printTickets(tickets);

        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber(winningNumbers);

        LottoJudge judge = new LottoJudge(winningNumbers, bonusNumber);

        Map<LottoRules, Integer> stats = evaluate(tickets, judge);
        printStats(stats, amount);
    }

    private static int readAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                int amount = parsePositiveInt(Console.readLine());
                validateAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void validateAmount(int amount) {
        if (amount < TICKET_PRICE)
            throw new IllegalArgumentException("[ERROR] 금액은 최소 " + TICKET_PRICE + "원 이상이어야 합니다.");
        if (amount % TICKET_PRICE != 0)
            throw new IllegalArgumentException("[ERROR] 금액은 " + TICKET_PRICE + "원 단위여야 합니다.");
    }

    private static int parsePositiveInt(String s) {
        if (s == null || s.isBlank())
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");

        try {
            int value = Integer.parseInt(s.trim());
            if (value <= 0)
                throw new IllegalArgumentException("[ERROR] 숫자는 양수여야 합니다.");
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
        }
    }

    private static List<Lotto> issueTickets(int amount) {
        int count = amount / TICKET_PRICE;
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");

        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(MIN, MAX, REQUIRED_SIZE));
            Collections.sort(numbers);
            list.add(new Lotto(numbers));
        }
        return list;
    }

    private static void printTickets(List<Lotto> tickets) {
        for (Lotto t : tickets)
            System.out.println(t.getNumbers());
        System.out.println();
    }

    private static List<Integer> readWinningNumbers() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                List<Integer> nums = parseNumberList(Console.readLine());
                validateSixNumbers(nums);
                return nums;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                int bonus = parsePositiveInt(Console.readLine());

                if (bonus < MIN || bonus > MAX)
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + MIN + "부터 " + MAX + " 사이여야 합니다.");
                if (winningNumbers.contains(bonus))
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");

                return bonus;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Integer> parseNumberList(String line) {
        if (line == null || line.isBlank())
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");

        String[] parts = line.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String p : parts) {
            try {
                numbers.add(Integer.parseInt(p.trim()));
            } catch (Exception e) {
                throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있습니다.");
            }
        }
        return numbers;
    }

    private static void validateSixNumbers(List<Integer> nums) {
        if (nums.size() != REQUIRED_SIZE)
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + REQUIRED_SIZE + "개여야 합니다.");

        boolean[] seen = new boolean[MAX + 1];
        for (int n : nums) {
            if (n < MIN || n > MAX)
                throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN + "부터 " + MAX + " 사이여야 합니다.");
            if (seen[n])
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
            seen[n] = true;
        }
    }

    private static Map<LottoRules, Integer> evaluate(List<Lotto> tickets, LottoJudge judge) {
        Map<LottoRules, Integer> stats = new EnumMap<>(LottoRules.class);
        for (Lotto t : tickets) {
            LottoRules rank = judge.judge(t);
            stats.put(rank, stats.getOrDefault(rank, 0) + 1);
        }
        return stats;
    }

    private static void printStats(Map<LottoRules, Integer> stats, int amount) {
        System.out.println("당첨 통계");
        System.out.println("---");

        printLine(LottoRules.FIFTH, stats);
        printLine(LottoRules.FOURTH, stats);
        printLine(LottoRules.THIRD, stats);
        printLine(LottoRules.SECOND, stats);
        printLine(LottoRules.FIRST, stats);

        long revenue = calculateRevenue(stats);
        double rate = revenue * 100.0 / amount;

        System.out.printf("총 수익률은 %.1f%%입니다.%n", round1(rate));
    }

    private static void printLine(LottoRules rule, Map<LottoRules, Integer> stats) {
        if (rule == LottoRules.MISS) return;
        int count = stats.getOrDefault(rule, 0);
        System.out.println(rule.label() + count + "개");
    }

    private static long calculateRevenue(Map<LottoRules, Integer> stats) {
        long total = 0;
        for (Map.Entry<LottoRules, Integer> e : stats.entrySet())
            total += e.getKey().prize() * e.getValue();
        return total;
    }

    private static double round1(double v) {
        return Math.round(v * 10.0) / 10.0;
    }
}
