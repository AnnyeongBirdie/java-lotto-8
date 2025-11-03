package lotto;

import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

public class WinningNumbersTest {

    @DisplayName("당첨 번호 리스트가 null이면 예외가 발생한다.")
    @Test
    void 당첨_번호_리스트가_null이면_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(null, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호 목록이 null일 수 없습니다."); // 또는 선택한 key
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다.")
    @Test
    void 당첨_번호_개수가_6개가_아니면_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개여야 합니다.");
    }

    @DisplayName("당첨 번호에 null 값이 포함되어 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호에_null_값이_포함되면_예외() {
        List<Integer> nums = new ArrayList<>(Arrays.asList(1,2,null,4,5,6));
        assertThatThrownBy(() -> new LottoWinningNumbers(nums, 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호에 null 값이 포함되어 있습니다.");
    }

    @DisplayName("당첨 번호가 1보다 작거나 45보다 크면 예외가 발생한다.")
    @Test
    void 당첨_번호_범위_위반시_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(List.of(0,2,3,4,5,6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호_중복_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(List.of(1,2,3,4,5,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }

    @DisplayName("보너스 번호가 1보다 작거나 45보다 크면 예외가 발생한다.")
    @Test
    void 보너스_번호_범위_위반시_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외() {
        assertThatThrownBy(() -> new LottoWinningNumbers(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("유효한 당첨 번호와 보너스 번호는 예외 없이 생성된다.")
    @Test
    void 유효한_당첨_번호와_보너스는_예외_없이_생성() {
        assertThatCode(() -> new LottoWinningNumbers(List.of(1,2,3,4,5,6), 7))
                .doesNotThrowAnyException();
    }


}
