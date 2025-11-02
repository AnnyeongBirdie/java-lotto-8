package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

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
                .hasMessage("numbers.null.list");
    }

    @DisplayName("로또 번호의 개수가 6개가 보다 적으면 예외가 발생한다.")
    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.size.invalid");
    }

    @DisplayName("로또 번호의 개수가 6개가 보다 많으면 예외가 발생한다.")
    @Test
    void 로또_번호의_개수가_6개보다_많으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,6,7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.size.invalid");
    }

    @DisplayName("로또 번호가 null을 포함하고 있으면 예외가 발생한다")
    @Test
    void 로또_번호가_null을_포함하고_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,null,5,6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.null.element");
    }

    @DisplayName("로또 번호가 1 보다 작으면 예외가 발생한다.")
    @Test
    void 로또_번호가_1_보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0,1,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.range.invalid");
    }

    @DisplayName("로또 번호가 45 보다 크면 예외가 발생한다.")
    @Test
    void 로또_번호가_45_보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,99)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.range.invalid");
    }

    @DisplayName("로또 번호가 중복되면 예외가 발생한다.")
    @Test
    void 로또_번호가_중복되면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5,5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("numbers.duplicate");
    }

}
