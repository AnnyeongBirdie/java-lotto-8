package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.model.LottoConsts.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    private void validate(List<Integer> numbers) {
        requireNonNull(numbers);
        requireSize(numbers);
        requireRangeAndNoDup(numbers);
    }

    private void requireNonNull(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호 리스트가 null입니다.");
        }
    }

    private void requireSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + REQUIRED_SIZE + "개여야 합니다.");
        }
    }

    private void requireRangeAndNoDup(List<Integer> numbers) {
        Set<Integer> seen = new HashSet<>();
        for (Integer n : numbers) {
            validateNotNull(n);
            validateRange(n);
            validateNotDuplication(n, seen);
        }
    }

    private static void validateNotNull(Integer n) {
        if (n == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 null을 포함할 수 없습니다.");
        }
    }

    private static void validateRange(Integer n) {
        if (n < MIN || n > MAX) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN + "부터 " + MAX + " 사이여야 합니다.");
        }
    }

    private static void validateNotDuplication(Integer n, Set<Integer> seen) {
        if (!seen.add(n)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }
}
