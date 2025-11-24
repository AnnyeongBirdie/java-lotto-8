package lotto.domain;

import java.util.Arrays;

// lottery prize tiers as enum (first place winner, second place winner, etc.)
public enum LottoRules {
    FIRST(6, 2_000_000_000L),
    SECOND(5, 30_000_000L),      // 5 matches + bonus
    THIRD(5, 1_500_000L),        // 5 matches only
    FOURTH(4, 50_000L),
    FIFTH(3, 5_000L),
    MISS(0, 0L);                 // losing ticket

    // instance variables
    private final int matchCount;
    private final long prize;

    // constructor
    LottoRules(int matchCount, long prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }

    // getter method
    public long prize() {
        return prize;
    }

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