package lotto.model;

import java.util.List;

public class LottoValidator {

    private LottoValidator() {
        // 인스턴스 생성 방지 (유틸 클래스)
    }

    public static void validateNotEmpty(String input, String fieldName) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] " + fieldName + "은(는) 비어 있을 수 없습니다.");
        }
    }

    public static void validateSixUniqueNumbers(List<Integer> numbers, String fieldName, int min, int max, int requiredSize) {
        if (numbers.size() != requiredSize) {
            throw new IllegalArgumentException("[ERROR] " + fieldName + "은(는) "+ requiredSize + "개여야 합니다.");
        }

        boolean[] seen = new boolean[max + 1];
        for (int n : numbers) {
            if (n < min || n > max) {
                throw new IllegalArgumentException("[ERROR] " + fieldName + "은(는) "+ min + "~" + max + " 범위여야 합니다.");
            }
            if (seen[n]) {
                throw new IllegalArgumentException("[ERROR] " + fieldName + "은(는) 중복될 수 없습니다." );
            }
            seen[n] = true;
        }
    }

    public static void validateBonusRange(int bonus, int min, int max) {
        if (bonus < min || bonus > max) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + min + "~" + max + " 사이여야 합니다.");
        }
    }

    public static void validateBonusNotInWinning(List<Integer> winning, int bonus) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public static void validatePurchaseUnit(int amount, int unit) {
        if (amount % unit != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 " + unit + "원 단위여야 합니다.");
        }
    }
}
