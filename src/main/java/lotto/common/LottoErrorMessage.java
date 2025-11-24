package lotto.common;

public enum LottoErrorMessage {

    EMPTY_INPUT("[ERROR] %s은(는) 비어 있을 수 없습니다."),
    SIZE_MISMATCH("[ERROR] %s은(는) %d개여야 합니다."),
    OUT_OF_RANGE("[ERROR] %s은(는) %d~%d 범위여야 합니다."),
    DUPLICATED_NUMBER("[ERROR] %s은(는) 중복될 수 없습니다."),
    BONUS_OVERLAP("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_UNIT("[ERROR] 금액은 %d원 단위여야 합니다."),
    POSITIVE_ONLY("[ERROR] 숫자는 양수여야 합니다."),
    NUMBER_ONLY("[ERROR] 숫자만 입력해야 합니다."),
    NULL_LIST("[ERROR] %s 리스트가 null입니다."),
    NULL_ELEMENT("[ERROR] %s에 null 값이 포함되어 있습니다.");

    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
