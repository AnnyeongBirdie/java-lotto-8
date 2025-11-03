package lotto;

import java.util.ArrayList;
import java.util.List;

import static lotto.model.LottoConsts.*;

public class LottoParser {

    public static int parsePurchaseAmount(String input) {
        int amount = parsePositiveInt(input);
        if (amount % TICKET_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위여야 합니다.");
        }
        return amount;
    }

    public static List<Integer> parseWinningNumbers(String input) {
        List<Integer> nums = parseCommaNumbers(input);
        validateSixUnique(nums);
        return nums;
    }

    public static int parseBonusNumber(String input, List<Integer> winning) {
        int bonus = parsePositiveInt(input);
        if (bonus < MIN || bonus > MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위여야 합니다.");
        }
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        return bonus;
    }

    private static int parsePositiveInt(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");
        }

        try {
            int n = Integer.parseInt(input.trim());
            if (n <= 0) {
                throw new IllegalArgumentException("[ERROR] 숫자는 양수여야 합니다.");
            }
            return n;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }
    }

    private static List<Integer> parseCommaNumbers(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");
        }

        String[] parts = input.split(",");
        List<Integer> nums = new ArrayList<>();
        try {
            for (String p : parts) {
                nums.add(Integer.parseInt(p.trim()));
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }
        return nums;
    }

    private static void validateSixUnique(List<Integer> nums) {
        if (nums.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 번호는 6개여야 합니다.");
        }

        boolean[] seen = new boolean[MAX + 1];
        for (int n : nums) {
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 번호는 1~45 범위여야 합니다.");
            }
            if (seen[n]) {
                throw new IllegalArgumentException("[ERROR] 번호는 중복될 수 없습니다.");
            }
            seen[n] = true;
        }
    }
}
