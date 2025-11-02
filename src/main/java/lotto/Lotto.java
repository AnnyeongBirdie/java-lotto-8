package lotto;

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
        this.numbers = numbers;
    }

    public static int getPrice() {
        return LOTTO_TICKET_PRICE;
    }

    public List<Integer> getNumbers() {
        return numbers;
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
            throw new IllegalArgumentException("numbers.null.list");
        }
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("numbers.size.invalid");
        }
    }

    private static void validateNumbersFilled(List<Integer> numbers) {
        if (numbers.stream().anyMatch( Objects::isNull)) {
            throw new IllegalArgumentException("numbers.null.element");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        if (numbers.stream().anyMatch(num -> num < MIN_NUMBER || num > MAX_NUMBER)) {
            throw new IllegalArgumentException("numbers.range.invalid");
        }
    }

    private static void validateDuplication(List<Integer> numbers) {
        if (numbers.stream().distinct().count() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("numbers.duplicate");
        }
    }


}
