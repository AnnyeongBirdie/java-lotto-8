package lotto.domain;

import java.util.List;
import lotto.validator.LottoValidator;

import static lotto.common.LottoConsts.*;

// Lotto 는 번호 6개를 가진 도메인 객체이며 불변이다.
public class Lotto {

    private final List<Integer> numbers;

    // Lotto 생성자는 전달받은 numbers 리스트를 도메인 규칙에 따라 유효성 검사한 후 불변 리스트로 저장한다.
    public Lotto(List<Integer> numbers) {
        // 도메인 규칙 검증: 6개, 범위, 중복 등
        LottoValidator.validateSixUniqueNumbers(
                numbers,
                "로또 번호",
                MIN,
                MAX,
                REQUIRED_SIZE
        );

        // Immutable 유지
        this.numbers = List.copyOf(numbers);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
