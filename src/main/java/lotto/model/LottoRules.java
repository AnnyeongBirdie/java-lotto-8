package lotto.model;

import java.util.Arrays;

// lottery prize tiers as enum (first place winner, second place winner, etc.)
public enum LottoRules {
    FIRST(6, false, 2_000_000_000L, "6개 일치 (2,000,000,000원) - "),
    SECOND(5, true,   30_000_000L, "5개 일치, 보너스 볼 일치 (30,000,000원) - "),
    THIRD(5, false,   1_500_000L,  "5개 일치 (1,500,000원) - "),
    FOURTH(4, false,  50_000L,     "4개 일치 (50,000원) - "),
    FIFTH(3, false,   5_000L,      "3개 일치 (5,000원) - "),
    MISS(0, false,    0L,          ""); // losing ticket

    // instance variables
    private final int matchCount;
    private final boolean bonus;
    private final long prize;
    private final String label;

    // constructor
    LottoRules(int matchCount, boolean bonus, long prize, String label) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.prize = prize;
        this.label = label;
    }

    // getter method

    public long prize() { return prize; }
    public String label() { return label; }

    // factory method

    public static LottoRules of(int matches, boolean bonusMatch) {
        if (matches == 5) {
            return bonusMatch ? SECOND : THIRD; // special case for 5 matches
        }
        return Arrays.stream(values())
                .filter(r -> r.matchCount == matches && r != MISS && r != SECOND && r != THIRD)
                .findFirst()
                .orElse(MISS);
    }
}
