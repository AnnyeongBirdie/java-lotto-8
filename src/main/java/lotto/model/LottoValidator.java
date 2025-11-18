package lotto.model;

import java.util.List;
import org.junit.platform.commons.util.StringUtils;

public class LottoValidator {

    private LottoValidator() {
        // 인스턴스 생성 방지 (유틸 클래스)
    }

    public static void validateNotEmpty(String input, String fieldName) {
        if (StringUtils.isBlank(input)) {
            throw new IllegalArgumentException(LottoErrorMessage.EMPTY_INPUT.format(fieldName));
        }
    }

    public static void validateSixUniqueNumbers(List<Integer> numbers, String fieldName, int min, int max, int requiredSize) {
        if (numbers.size() != requiredSize) {
            throw new IllegalArgumentException(LottoErrorMessage.SIZE_MISMATCH.format(fieldName, requiredSize));
        }

        boolean[] seen = new boolean[max + 1];
        for (int n : numbers) {
            if (n < min || n > max) {
                throw new IllegalArgumentException(LottoErrorMessage.OUT_OF_RANGE.format(fieldName, min, max));
            }
            if (seen[n]) {
                throw new IllegalArgumentException(LottoErrorMessage.DUPLICATED_NUMBER.format(fieldName));
            }
            seen[n] = true;
        }
    }

    public static void validateBonusRange(int bonus, String fieldName, int min, int max) {
        if (bonus < min || bonus > max) {
            throw new IllegalArgumentException(LottoErrorMessage.OUT_OF_RANGE.format(fieldName, min, max));
        }
    }


    public static void validateBonusNotInWinning(List<Integer> winning, int bonus) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException(LottoErrorMessage.BONUS_OVERLAP.format());
        }
    }

    public static void validatePurchaseUnit(int amount, int unit) {
        if (amount % unit != 0) {
            throw new IllegalArgumentException(LottoErrorMessage.INVALID_UNIT.format(unit));
        }
    }
}
