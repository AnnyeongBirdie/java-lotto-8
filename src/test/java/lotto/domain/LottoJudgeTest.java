package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@DisplayName("LottoJudge - 등수 판정 및 유효성 (flat)")
class LottoJudgeTest {

    private Lotto ticket(Integer... nums) {
        return new Lotto(List.of(nums));
    }

    // ─────────── 등수 판정 ───────────

    @Test
    @DisplayName("3개 일치 → FIFTH(5등)")
    void three_match_is_fifth() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,3,40,41,42))).isEqualTo(LottoRules.FIFTH);
    }

    @Test
    @DisplayName("4개 일치 → FOURTH(4등)")
    void four_match_is_fourth() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,3,4,40,41))).isEqualTo(LottoRules.FOURTH);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 불일치 → THIRD(3등)")
    void five_match_no_bonus_is_third() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,3,4,5,40))).isEqualTo(LottoRules.THIRD);
    }

    @Test
    @DisplayName("5개 일치 + 보너스 일치 → SECOND(2등)")
    void five_match_with_bonus_is_second() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,3,4,5,7))).isEqualTo(LottoRules.SECOND);
    }

    @Test
    @DisplayName("6개 일치 → FIRST(1등)")
    void six_match_is_first() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,3,4,5,6))).isEqualTo(LottoRules.FIRST);
    }

    @Test
    @DisplayName("3개 미만 일치 → MISS")
    void less_than_three_match_is_miss() {
        LottoJudge judge = new LottoJudge(List.of(1,2,3,4,5,6), 7);
        assertThat(judge.judge(ticket(1,2,40,41,42,43))).isEqualTo(LottoRules.MISS);
    }

    // ─────────── 유효성 검증 ───────────

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외")
    void winning_numbers_must_be_six() {
        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6"); // 개수
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외")
    void winning_numbers_cannot_duplicate() {
        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5,5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("당첨 번호가 1~45 범위 밖이면 예외")
    void winning_numbers_must_be_in_range() {
        assertThatThrownBy(() -> new LottoJudge(List.of(0,2,3,4,5,6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1")
                .hasMessageContaining("45");

        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5,46), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1")
                .hasMessageContaining("45");
    }

    @Test
    @DisplayName("보너스 번호가 1~45 범위 밖이면 예외")
    void bonus_must_be_in_range() {
        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5,6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("보너스");

        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5,6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("보너스");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복이면 예외")
    void bonus_cannot_duplicate_with_winning() {
        assertThatThrownBy(() -> new LottoJudge(List.of(1,2,3,4,5,7), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("보너스")
                .hasMessageContaining("중복");
    }
}
