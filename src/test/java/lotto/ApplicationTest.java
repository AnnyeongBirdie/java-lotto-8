package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Application - 전체 통합 테스트")
class ApplicationTest extends NsTest {
    private static final String ERROR_MESSAGE = "[ERROR]";

    @Test
    @DisplayName("전체 기능 테스트: 구매 -> 발행 -> 당첨 확인 -> 수익률 계산")
    void 기능_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("8000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "8개를 구매했습니다.",
                            "[8, 21, 23, 41, 42, 43]",
                            "[3, 5, 11, 16, 32, 38]",
                            "[7, 11, 16, 35, 36, 44]",
                            "[1, 8, 11, 31, 41, 42]",
                            "[13, 14, 16, 38, 42, 45]",
                            "[7, 11, 30, 40, 42, 43]",
                            "[2, 13, 22, 32, 38, 45]",
                            "[1, 3, 5, 14, 22, 45]",
                            "3개 일치 (5,000원) - 1개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 0개",
                            "총 수익률은 62.5%입니다."
                    );
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 잘못된 구매 금액 입력")
    void 예외_테스트_잘못된_구매금액() {
        assertSimpleTest(() -> {
            runException("1000j");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("예외 테스트: 1000원 미만 구매 금액")
    void 예외_테스트_천원미만() {
        assertSimpleTest(() -> {
            runException("500");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("예외 테스트: 1000원 단위가 아닌 금액")
    void 예외_테스트_천원단위아님() {
        assertSimpleTest(() -> {
            runException("8500");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("예외 테스트: 잘못된 당첨 번호 형식")
    void 예외_테스트_당첨번호_형식() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    runException("8000", "1,2,3,4,5");  // 6개가 아님
                    assertThat(output()).contains(ERROR_MESSAGE);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 당첨 번호에 중복 존재")
    void 예외_테스트_당첨번호_중복() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    runException("8000", "1,2,3,4,5,5");  // 중복
                    assertThat(output()).contains(ERROR_MESSAGE);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 당첨 번호 범위 초과")
    void 예외_테스트_당첨번호_범위초과() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    runException("8000", "1,2,3,4,5,46");  // 45 초과
                    assertThat(output()).contains(ERROR_MESSAGE);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 보너스 번호가 당첨 번호와 중복")
    void 예외_테스트_보너스번호_중복() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    runException("8000", "1,2,3,4,5,6", "6");  // 보너스 6은 당첨 번호에 이미 존재
                    assertThat(output()).contains(ERROR_MESSAGE);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 보너스 번호 범위 초과")
    void 예외_테스트_보너스번호_범위초과() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    runException("8000", "1,2,3,4,5,6", "46");  // 45 초과
                    assertThat(output()).contains(ERROR_MESSAGE);
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("기능 테스트: 모든 티켓이 낙첨")
    void 기능_테스트_모두_낙첨() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("3000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "3개를 구매했습니다.",
                            "3개 일치 (5,000원) - 0개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 0개",
                            "총 수익률은 0.0%입니다."
                    );
                },
                List.of(11, 12, 13, 14, 15, 16),  // 당첨 번호와 전혀 안 맞음
                List.of(21, 22, 23, 24, 25, 26),
                List.of(31, 32, 33, 34, 35, 36)
        );
    }

    @Test
    @DisplayName("기능 테스트: 1등 당첨")
    void 기능_테스트_1등_당첨() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "[1, 2, 3, 4, 5, 6]",
                            "3개 일치 (5,000원) - 0개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 1개"
                    );
                    assertThat(output()).contains("총 수익률은");
                    // 수익률 = 2,000,000,000 / 1,000 * 100 = 200,000,000%
                },
                List.of(1, 2, 3, 4, 5, 6)  // 정확히 당첨 번호와 일치
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}