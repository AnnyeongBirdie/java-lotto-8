package lotto;

import java.util.Arrays;
import java.util.List;
import lotto.model.LottoValidator;

import static lotto.model.LottoConsts.*;

public class LottoParser {

    public static int parsePurchaseAmount(String input) {
        LottoValidator.validateNotEmpty(input, "구매 금액");
        int amount = parsePositiveInt(input);
        LottoValidator.validatePurchaseUnit(amount, TICKET_PRICE);
        return amount;
    }

    public static List<Integer> parseWinningNumbers(String input) {
        LottoValidator.validateNotEmpty(input, "당첨 번호");
        List<Integer> nums = parseCommaNumbers(input);
        LottoValidator.validateSixUniqueNumbers(nums, "당첨 번호", MIN, MAX, REQUIRED_SIZE);
        return nums;
    }

    public static int parseBonusNumber(String input, List<Integer> winning) {
        LottoValidator.validateNotEmpty(input, "보너스 번호");
        int bonus = parsePositiveInt(input);
        LottoValidator.validateBonusRange(bonus, MIN, MAX);
        LottoValidator.validateBonusNotInWinning(winning, bonus);
        return bonus;
    }

    private static int parsePositiveInt(String input) {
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
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }
    }
}

