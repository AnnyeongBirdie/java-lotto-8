package lotto.parser;

import java.util.Arrays;
import java.util.List;
import lotto.validator.LottoValidator;

import static lotto.common.LottoConsts.*;
import static lotto.common.LottoErrorMessage.*;

// LottoParser 는 View 에서 입력 받은 문자열을 도메인 계층에서 사용할 수 있도록 숫자, 리스트 형태로 변형해준다

public class LottoParser {

    private LottoParser() {
        // 인스턴스 생성 방지
    }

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
        LottoValidator.validateBonusRange(bonus, "보너스 번호", MIN, MAX);
        LottoValidator.validateBonusNotInWinning(winning, bonus);
        return bonus;
    }

    private static int parsePositiveInt(String input) {
        String trimmed = input.trim();
        try {
            int n = Integer.parseInt(trimmed);
            if (n <= 0) {
                throw new IllegalArgumentException(POSITIVE_ONLY.format()); // 0 은 여기서 캐치
            }
            return n;
        } catch (NumberFormatException e) {
            // 진짜 숫자로 파싱이 안 될 때만 NUMBER_ONLY
            throw new IllegalArgumentException(NUMBER_ONLY.format());
        }
    }

    private static List<Integer> parseCommaNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_ONLY.format());
        }
    }
}

