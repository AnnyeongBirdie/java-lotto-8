package lotto.validator;

import static lotto.common.LottoConsts.MAX;
import static lotto.common.LottoConsts.MIN;
import static lotto.common.LottoConsts.REQUIRED_SIZE;
import static lotto.common.LottoConsts.TICKET_PRICE;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoValidatorTest {

    @Test
    @DisplayName("validateNotEmpty: null 또는 공백이 아니면 예외가 발생하지 않는다")
    void validateNotEmpty_validInput_pass() {
        assertDoesNotThrow(() -> LottoValidator.validateNotEmpty("1", "구매 금액"));
    }

    @Test
    @DisplayName("validateNotEmpty: 빈 문자열이면 예외를 던진다")
    void validateNotEmpty_empty_fail() {
        assertThatThrownBy(() -> LottoValidator.validateNotEmpty("", "구매 금액"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있을 수 없습니다");
    }

    @Test
    @DisplayName("validateNotEmpty: null 이면 예외를 던진다")
    void validateNotEmpty_null_fail() {
        assertThatThrownBy(() -> LottoValidator.validateNotEmpty(null, "구매 금액"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있을 수 없습니다");
    }

    @Test
    @DisplayName("validateNotEmpty: 공백만 있는 문자열이면 예외를 던진다")
    void validateNotEmpty_spaceOnly_fail() {
        assertThatThrownBy(() -> LottoValidator.validateNotEmpty(" ", "구매 금액"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("비어 있을 수 없습니다");
    }

    @Test
    @DisplayName("validateSixUniqueNumbers: 1~45 범위의 서로 다른 6개 숫자는 통과한다")
    void validateSixUniqueNumbers_validNumbers_pass() {
        assertDoesNotThrow(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(1, 2, 3, 4, 5, 6),
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        );
    }

    @Test
    @DisplayName("validateSixUniqueNumbers: 숫자가 6개가 아니면 예외를 던진다")
    void validateSixUniqueNumbers_wrongSize_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(1, 2, 3, 4, 5), // 5개
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }


    @Test
    @DisplayName("validateSixUniqueNumbers: 0이 포함되면 예외를 던진다")
    void validateSixUniqueNumbers_wrongRange_zero_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(0, 1, 2, 3, 4, 5), // 숫자 < MIN
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateSixUniqueNumbers: 음수가 포함되면 예외를 던진다")
    void validateSixUniqueNumbers_wrongRange_negativeNumber_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(-1, 1, 2, 3, 4, 5), // 숫자 < MIN
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateSixUniqueNumbers: 45보다 큰 수가 포함되면 예외를 던진다")
    void validateSixUniqueNumbers_wrongRange_tooBig_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(46, 1, 2, 3, 4, 5), // 숫자 > MAX
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateSixUniqueNumbers: 범위를 벗어나는 숫자가 여러 개 있어도 예외를 던진다")
    void validateSixUniqueNumbers_wrongRange_multiple_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(46, -1, 0, 3, 4, 5), // 범위를 벗어나는 숫자가 여러 개 있는 경우
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }


    @Test
    @DisplayName("validateSixUniqueNumbers: 입력한 숫자가 중복인지 확인한다")
    void validateSixUniqueNumbers_duplicate_fail() {
        assertThatThrownBy(() ->
                LottoValidator.validateSixUniqueNumbers(
                        List.of(1, 1, 2, 3, 4, 5), // 같은 숫자 중복
                        "당첨 번호",
                        MIN,
                        MAX,
                        REQUIRED_SIZE
                )
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }

    @Test
    @DisplayName("validateBonusRange: 1~45 사이의 숫자는 통과한다")
    void validateBonusRange_valid_pass() {
        assertDoesNotThrow(() ->
                LottoValidator.validateBonusRange(1, "보너스 번호", MIN, MAX)
        );
    }

    @Test
    @DisplayName("validateBonusRange: 0이면 예외를 던진다")
    void validateBonusRange_outOfRange_zero_fail() {
        assertThatThrownBy(() -> LottoValidator.validateBonusRange(0, "보너스 번호", MIN, MAX)
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateBonusRange: 음수면 예외를 던진다")
    void validateBonusRange_outOfRange_negativeNumber_fail() {
        assertThatThrownBy(() -> LottoValidator.validateBonusRange(-1, "보너스 번호", MIN, MAX)
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateBonusRange: 45보다 큰 수이면 예외를 던진다")
    void validateBonusRange_outOfRange_tooBig_fail() {
        assertThatThrownBy(() -> LottoValidator.validateBonusRange(46, "보너스 번호", MIN, MAX)
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1~45 범위여야 합니다");
    }

    @Test
    @DisplayName("validateBonusNotInWinning: 보너스 번호가 당첨 번호와 중복되지 않으면 통과한다")
    void validateBonusNotInWinning_notInWinning_pass() {
        assertDoesNotThrow(() ->
                LottoValidator.validateBonusNotInWinning(List.of(1,2,3,4,5,6), 7)
        );
    }

    @Test
    @DisplayName("validateBonusNotInWinning: 보너스 번호가 당첨 번호와 중복이면 예외를 던진다")
    void validateBonusNotInWinning_duplicate_fail() {
        assertThatThrownBy(() -> LottoValidator.validateBonusNotInWinning(List.of(1,2,3,4,5,6), 6)
        ).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복될 수 없습니다");
    }

    @Test
    @DisplayName("validatePurchaseUnit: 1000원 단위면 통과한다")
    void validatePurchaseUnit_valid_pass() {
        assertDoesNotThrow(() -> LottoValidator.validatePurchaseUnit(9000, TICKET_PRICE));
    }

    @Test
    @DisplayName("validatePurchaseUnit: 1000원 미만이면 예외를 던진다")
    void validatePurchaseUnit_invalidUnit_lessThanTicketPrice_fail() {
        assertThatThrownBy(() -> LottoValidator.validatePurchaseUnit(999, TICKET_PRICE) // 1000원 이하 구매 시도
        ).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("1000원 단위여야 합니다");
    }

     @Test
     @DisplayName("validatePurchaseUnit: 1000원 단위가 아니면 예외를 던진다")
     void validatePurchaseUnit_invalidUnit_looseChange_fail() {
         assertThatThrownBy(() -> LottoValidator.validatePurchaseUnit(1500, TICKET_PRICE) // 잔돈 (500원)
         ).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("1000원 단위여야 합니다");
     }

}

