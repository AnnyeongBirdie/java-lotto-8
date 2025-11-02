package lotto;

import static lotto.LottoRules.REQUIRED_SIZE;
import static lotto.LottoRules.MIN_NUMBER;
import static lotto.LottoRules.MAX_NUMBER;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WinningNumbers {
    // fields
    private final List<Integer> numbers;
    private final int bonusNumber;

    // constructor
    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        validate(numbers, bonusNumber);
        this.numbers = new ArrayList<>(numbers);
        this.bonusNumber = bonusNumber;
    }

    // validation methods
    private void validate(List<Integer> numbers, int bonusNumber) {

        validateNumbersProvided(numbers);
        validateSize(numbers);
        validateNumbersFilled(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
        validateBonusRange(bonusNumber);
        validateBonusNotInMain(numbers, bonusNumber);
    }

    private static void validateBonusRange(int bonusNumber) {
        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateBonusNotInMain(List<Integer> numbers, int bonusNumber) {
        if (numbers.stream().anyMatch(num -> num == bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateNumbersFilled(List<Integer> numbers) {
        if (numbers.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 null 값이 포함되어 있습니다.");
        }
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private static void validateNumbersProvided(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호 목록이 null일 수 없습니다.");
        }
    }

    // getters

}
