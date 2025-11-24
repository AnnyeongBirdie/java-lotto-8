package lotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.validator.LottoValidator;

import static lotto.common.LottoConsts.*;

public class LottoJudge {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoJudge(List<Integer> winningNumbers, int bonusNumber) {
        LottoValidator.validateSixUniqueNumbers(winningNumbers, "당첨 번호", MIN, MAX, REQUIRED_SIZE);
        LottoValidator.validateBonusRange(bonusNumber, "보너스 번호", MIN, MAX);
        LottoValidator.validateBonusNotInWinning(winningNumbers, bonusNumber);

        this.winningNumbers = List.copyOf(winningNumbers);
        this.bonusNumber = bonusNumber;
    }

    public LottoRules judge(Lotto ticket) {
        int matches = countMatches(ticket.getNumbers());
        if (matches < 3) {
            return LottoRules.MISS;
        }
        boolean bonusMatch = ticket.getNumbers().contains(bonusNumber);
        return LottoRules.of(matches, bonusMatch);
    }

    private int countMatches(List<Integer> ticketNumbers) {
        Set<Integer> win = new HashSet<>(winningNumbers);
        return (int) ticketNumbers
                .stream()
                .filter(win::contains)
                .count();
    }
}