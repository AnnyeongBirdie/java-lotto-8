package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.model.LottoConsts.*;

public class LottoJudge {

    private final List<Integer> winningNumbers;
    private final int bonusNumber;

    public LottoJudge(List<Integer> winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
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
        int count = 0;
        for (Integer n : ticketNumbers) {
            if (win.contains(n)) {
                count++;
            }
        }
        return count;
    }

    private void validate(List<Integer> winningNumbers, int bonusNumber) {
        validateWinningNumbers(winningNumbers);
        validateBonusNumber(winningNumbers, bonusNumber);
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        validateSize(winningNumbers);

        boolean[] seen = new boolean[MAX + 1];
        for (int n : winningNumbers) {
            validateWinningNumbersRange(n);
            validateWinningNumbersNoDup(n, seen);
        }
    }

    private static void validateWinningNumbersNoDup(int n, boolean[] seen) {
        if (seen[n]) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
        seen[n] = true;
    }

    private static void validateWinningNumbersRange(int n) {
        if (n < MIN || n > MAX) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 범위여야 합니다.");
        }
    }

    private static void validateSize(List<Integer> winningNumbers) {
        if (winningNumbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + REQUIRED_SIZE + "개여야 합니다.");
        }
    }

    private void validateBonusNumber(List<Integer> winningNumbers, int bonusNumber) {
        validateBonusNumberRange(bonusNumber);
        validateBonusNumberNotInWinning(winningNumbers, bonusNumber);
    }

    private static void validateBonusNumberNotInWinning(List<Integer> winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < MIN || bonusNumber > MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + MIN + "부터 " + MAX + " 사이여야 합니다.");
        }
    }
}
