package lotto;

import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


import java.util.List;


class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @DisplayName("로또 번호가 null이면 예외가 발생한다.")
    @Test
    void 로또_번호가_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호가 있어야 합니다.");
    }

    @DisplayName("로또 번호의 개수가 6개가 보다 적으면 예외가 발생한다.")
    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개의 숫자여야 합니다.");
    }

    @DisplayName("로또 번호의 개수가 6개가 보다 많으면 예외가 발생한다.")
    @Test
    void 로또_번호의_개수가_6개보다_많으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,6,7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개의 숫자여야 합니다.");
    }

    @DisplayName("로또 번호가 null을 포함하고 있으면 예외가 발생한다")
    @Test
    void 로또_번호가_null을_포함하고_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1,2,3,null,5,6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 null을 포함할 수 없습니다.");
    }

    @DisplayName("로또 번호가 1 보다 작으면 예외가 발생한다.")
    @Test
    void 로또_번호가_1_보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0,1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1 부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("로또 번호가 45 보다 크면 예외가 발생한다.")
    @Test
    void 로또_번호가_45_보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,99)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1 부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("로또 번호가 중복되면 예외가 발생한다.")
    @Test
    void 로또_번호가_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }

    @DisplayName("유효한 로또 번호는 예외 없이 생성된다.")
    @Test
    void 유효한_로또_번호는_예외_없이_생성된다() {
        assertThatCode(() -> new Lotto(List.of(1,2,3,4,5,6)))
                .doesNotThrowAnyException();
    }

    @DisplayName("생성자에 전달한 리스트를 변경해도 Lotto 내부 상태는 변하지 않는다.")
    @Test
    void 원본_리스트_변경은_Lotto_내부상태에_영향을_주지_않는다() {
        List<Integer> original = new ArrayList<>(List.of(1,2,3,4,5,6));
        Lotto lotto = new Lotto(original);

        original.set(0, 99); // mutate original list

        assertThat(lotto.getNumbers()).containsExactly(1,2,3,4,5,6);
    }

    @DisplayName("getNumbers()로 반환된 리스트는 수정할 수 없다.")
    @Test
    void getNumbers는_수정할_수_없는_리스트를_반환한다() {
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));

        List<Integer> numbers = lotto.getNumbers();

        assertThatThrownBy(() -> numbers.add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }

}
