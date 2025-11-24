package lotto.dto;

/**
 * 로또 당첨 등수를 나타내는 DTO 용 enum
 * Domain 의 LottoRules 와 분리하여 View/Controller 레이어에서 사용
 */
public enum LottoRank {
    FIRST,      // 1등: 6개 일치
    SECOND,     // 2등: 5개 일치 + 보너스
    THIRD,      // 3등: 5개 일치
    FOURTH,     // 4등: 4개 일치
    FIFTH,      // 5등: 3개 일치
    MISS        // 낙첨
}