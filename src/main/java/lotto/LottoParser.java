package lotto;

import java.util.ArrayList;
import java.util.List;

import static lotto.model.LottoConsts.*;

public class LottoParser {

    public static int parsePurchaseAmount(String input) {
        validateNotEmpty(input, "구매 금액");
        int amount = parsePositiveInt(input);
        validatePurchaseUnit(amount);
        return amount;
    }

    public static List<Integer> parseWinningNumbers(String input) {
        validateNotEmpty(input, "당첨 번호");
        List<Integer> nums = parseCommaNumbers(input);
        validateSixUnique(nums);
        return nums;
    }

    public static int parseBonusNumber(String input, List<Integer> winning) {
        validateNotEmpty(input, "보너스 번호");
        int bonus = parsePositiveInt(input);
        validateBonusRange(bonus);
        validateBonusNotInWinning(winning, bonus);
        return bonus;
    }

    private static int parsePositiveInt(String input) {
        // 여기서는 fieldName 없이 이미 상위 메서드에서 체크했기 때문에 기본 메시지 사용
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
        // 이것도 상위 메서드에서 이미 fieldName으로 체크함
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

    private static void validatePurchaseUnit(int amount) {
        if (amount % TICKET_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위여야 합니다.");
        }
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

    private static void validateBonusNotInWinning(List<Integer> winning, int bonus) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validateBonusRange(int bonus) {
        if (bonus < MIN || bonus > MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1~45 범위여야 합니다.");
        }
    }

    private static void validateNotEmpty(String input, String fieldName) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] " + fieldName + "은(는) 비어 있을 수 없습니다.");
        }
    }
}
