package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Lotto - 유효성 검증 (flat)")
class LottoTest {

    @Test
    @DisplayName("번호 개수가 6개를 초과하면 예외")
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6"); // 개수 관련 키워드
    }

    @Test
    @DisplayName("번호에 중복이 있으면 예외")
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("번호 리스트 자체가 null이면 예외")
    void 로또_번호가_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("null"); // 리스트 null
    }

    @Test
    @DisplayName("번호 개수가 6개보다 적으면 예외")
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6"); // 개수
    }

    @Test
    @DisplayName("번호 개수가 6개보다 많으면 예외")
    void 로또_번호의_개수가_6개보다_많으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6"); // 개수
    }

    @Test
    @DisplayName("번호에 null 원소가 포함되면 예외")
    void 로또_번호가_null을_포함하고_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1, 2, 3, null, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("null"); // 요소 null
    }

    @Test
    @DisplayName("번호가 1보다 작으면 예외")
    void 로또_번호가_1_보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1")      // 범위 키워드
                .hasMessageContaining("45");    // 범위 키워드
    }

    @Test
    @DisplayName("번호가 45보다 크면 예외")
    void 로또_번호가_45_보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 99)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1")
                .hasMessageContaining("45");
    }

    @Test
    @DisplayName("번호가 중복되면 예외")
    void 로또_번호가_중복되면_예외가_발생한다_중복() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("유효한 번호면 예외 없이 생성된다")
    void 유효한_로또_번호는_예외_없이_생성된다() {
        assertThatCode(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6)))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("생성자에 전달한 원본 리스트 변경이 내부 상태에 영향 없음")
    void 원본_리스트_변경은_Lotto_내부상태에_영향을_주지_않는다() {
        List<Integer> original = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto = new Lotto(original);
        original.set(0, 99); // 원본 변경
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("getNumbers()가 반환하는 리스트는 수정 불가")
    void getNumbers는_수정할_수_없는_리스트를_반환한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        List<Integer> numbers = lotto.getNumbers();
        assertThatThrownBy(() -> numbers.add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
