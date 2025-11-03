package lotto;

import static lotto.LottoConsts.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = List.copyOf(numbers); //defensive copy, unmodifiable
    }

    public List<Integer> getNumbers() {
        return numbers; //return already unmodifiable list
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
            if (n == null) {
                throw new IllegalArgumentException("[ERROR] 로또 번호에 null이 포함되어 있습니다.");
            }
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN + "부터 " + MAX + " 사이의 숫자여야 합니다.");
            }
            if (!seen.add(n)) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
            }
        }
    }
}
