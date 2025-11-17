package lotto;

import java.util.ArrayList;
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
}
