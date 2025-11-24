package lotto.parser;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static lotto.common.LottoConsts.*;
import static lotto.common.LottoErrorMessage.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoParserTest {

    // =====================================
    //   parsePurchaseAmount 테스트
    // =====================================

    @Test
    @DisplayName("구매 금액이 정상 입력이면 정수로 파싱된다")
    void parsePurchaseAmount_valid() {
        // given
        String input = String.valueOf(TICKET_PRICE * 5); // 예: 1000 * 5 = 5000

        // when
        int amount = LottoParser.parsePurchaseAmount(input);

        // then
        assertThat(amount).isEqualTo(TICKET_PRICE * 5);
    }

    @Test
    @DisplayName("구매 금액이 비어 있으면 예외가 발생한다")
    void parsePurchaseAmount_emptyInput() {
        // given
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> LottoParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EMPTY_INPUT.format("구매 금액"));
    }

    @Test
    @DisplayName("구매 금액이 숫자가 아니면 NUMBER_ONLY 에러가 발생한다")
    void parsePurchaseAmount_notNumber() {
        // given
        String input = "abc";

        // when & then
        assertThatThrownBy(() -> LottoParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NUMBER_ONLY.format());
    }

    @Test
    @DisplayName("구매 금액이 0 이하이면 POSITIVE_ONLY 에러가 발생한다")
    void parsePurchaseAmount_notPositive() {
        // given
        String input = "0";

        // when & then
        assertThatThrownBy(() -> LottoParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(POSITIVE_ONLY.format());
    }

    @Test
    @DisplayName("구매 금액이 로또 가격 단위가 아니면 INVALID_UNIT 에러가 발생한다")
    void parsePurchaseAmount_invalidUnit() {
        // given (예: 1000원이 단위일 때 1500 입력)
        String input = String.valueOf(TICKET_PRICE + 500);

        // when & then
        assertThatThrownBy(() -> LottoParser.parsePurchaseAmount(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_UNIT.format(TICKET_PRICE));
    }

    // =====================================
    //   parseWinningNumbers 테스트
    // =====================================

    @Test
    @DisplayName("당첨 번호가 정상 입력이면 6개의 숫자 리스트로 파싱된다")
    void parseWinningNumbers_valid() {
        // given
        String input = "1,2,3,4,5,6";

        // when
        List<Integer> numbers = LottoParser.parseWinningNumbers(input);

        // then
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    @DisplayName("당첨 번호 입력이 비어 있으면 예외가 발생한다")
    void parseWinningNumbers_emptyInput() {
        // given
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EMPTY_INPUT.format("당첨 번호"));
    }

    @Test
    @DisplayName("당첨 번호에 숫자가 아닌 값이 포함되면 NUMBER_ONLY 에러가 발생한다")
    void parseWinningNumbers_notNumber() {
        // given
        String input = "1,2,a,4,5,6";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NUMBER_ONLY.format());
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 SIZE_MISMATCH 에러가 발생한다")
    void parseWinningNumbers_wrongSize() {
        // given (5개만 입력)
        String input = "1,2,3,4,5";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(SIZE_MISMATCH.format("당첨 번호", REQUIRED_SIZE));
    }

    @Test
    @DisplayName("당첨 번호가 범위를 벗어나면 OUT_OF_RANGE 에러가 발생한다")
    void parseWinningNumbers_outOfRange() {
        // given (0은 MIN 보다 작다고 가정)
        String input = "0,2,3,4,5,6";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(OUT_OF_RANGE.format("당첨 번호", MIN, MAX));
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 DUPLICATED_NUMBER 에러가 발생한다")
    void parseWinningNumbers_duplicatedNumber() {
        // given (1이 두 번)
        String input = "1,1,2,3,4,5";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseWinningNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DUPLICATED_NUMBER.format("당첨 번호"));
    }

    // =====================================
    //   parseBonusNumber 테스트
    // =====================================

    @Test
    @DisplayName("보너스 번호가 정상 입력이면 정수로 파싱된다")
    void parseBonusNumber_valid() {
        // given
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = "7";

        // when
        int bonus = LottoParser.parseBonusNumber(input, winning);

        // then
        assertThat(bonus).isEqualTo(7);
    }

    @Test
    @DisplayName("보너스 번호 입력이 비어 있으면 예외가 발생한다")
    void parseBonusNumber_emptyInput() {
        // given
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = "   ";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(input, winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(EMPTY_INPUT.format("보너스 번호"));
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아니면 NUMBER_ONLY 에러가 발생한다")
    void parseBonusNumber_notNumber() {
        // given
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = "abc";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(input, winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NUMBER_ONLY.format());
    }

    @Test
    @DisplayName("보너스 번호가 0 이하이면 POSITIVE_ONLY 에러가 발생한다")
    void parseBonusNumber_notPositive() {
        // given
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = "0";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(input, winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(POSITIVE_ONLY.format());
    }

    @Test
    @DisplayName("보너스 번호가 범위를 벗어나면 OUT_OF_RANGE 에러가 발생한다")
    void parseBonusNumber_outOfRange() {
        // given (MAX 보다 큰 숫자라고 가정)
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = String.valueOf(MAX + 1);

        // when & then
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(input, winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(OUT_OF_RANGE.format("보너스 번호", MIN, MAX));
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 BONUS_OVERLAP 에러가 발생한다")
    void parseBonusNumber_duplicatedWithWinning() {
        // given (1이 당첨 번호와 중복)
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        String input = "1";

        // when & then
        assertThatThrownBy(() -> LottoParser.parseBonusNumber(input, winning))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(BONUS_OVERLAP.format());
    }
}
