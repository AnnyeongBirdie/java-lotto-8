package lotto;

import static lotto.LottoConsts.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LottoJudge {
    // fields
    private final List<Integer> numbers; //main winning numbers
    private final int bonusNumber;

    // constructor
    public LottoJudge(List<Integer> numbers, int bonusNumber) {
        validate(numbers, bonusNumber);
        this.numbers = List.copyOf(numbers);
        this.bonusNumber = bonusNumber;
    }
    
    // method for checking matches and determining prize
    public LottoRules judge(Lotto ticket) {
        int matches = countMatches(ticket.getNumbers());
        if (matches < 3) {
            return LottoRules.MISS;
        }
        boolean bonusMatch = ticket.getNumbers().contains(bonusNumber);
        return LottoRules.of(matches, bonusMatch);
    }
    
    // helper
    private int countMatches(List<Integer> ticketNumbers) {
        Set<Integer> win = new HashSet<>(numbers);
        int count = 0;
        for (Integer n : ticketNumbers) {
            if (win.contains(n)) {
                count++;
            }
        }
        return count; // total number of matches
    }

    // validation 
    private void validate(List<Integer> numbers, int bonusNumber) {
        validateMainNumbers(numbers);
        validateBonusNumber(numbers, bonusNumber);
    }

    private void validateMainNumbers(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 리스트가 null입니다.");
        }
        if (numbers.size() != REQUIRED_SIZE) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 " + REQUIRED_SIZE + "개여야 합니다.");
        }

        Set<Integer> seen = new HashSet<>();
        for (Integer n : numbers) {
            if (n == null) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호에 null이 포함되어 있습니다.");
            }
            if (n < MIN || n > MAX) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 " + MIN + "부터 " + MAX + " 사이의 숫자여야 합니다.");
            }
            if (!seen.add(n)) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
            }
        }
    }

    private void validateBonusNumber(List<Integer> numbers, int bonusNumber) {
        if (bonusNumber < MIN || bonusNumber > MAX) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 " + MIN + "부터 " + MAX + " 사이의 숫자여야 합니다.");
        }
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
