package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Lotto {
    private final List<Integer> numbers;
    private static final int LOTTO_TICKET_PRICE = 1000;
    private static final int REQUIRED_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers); //defensive copy
    }

    public static int getPrice() {
        return LOTTO_TICKET_PRICE;
    }

    public List<Integer> getNumbers() {
        return Collections.unmodifiableList(numbers); //return unmodifiable list
    }

    private void validate(List<Integer> numbers) {
        validateNumbersProvided(numbers);
        validateSize(numbers);
        validateNumbersFilled(numbers);
        validateRange(numbers);
        validateDuplication(numbers);
    }

    private static void validateNumbersProvided(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 로또 번호가 있어야 합니다.");
        }
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개의 숫자여야 합니다.");
        }
    }

    private static void validateNumbersFilled(List<Integer> numbers) {
        if (numbers.stream().anyMatch( Objects::isNull)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 null을 포함할 수 없습니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER)) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1 부터 45 사이의 숫자여야 합니다.");
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }


}
