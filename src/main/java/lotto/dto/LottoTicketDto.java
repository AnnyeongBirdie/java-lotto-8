package lotto.dto;

import java.util.List;

/**
 * 서비스 계층에서 컨트롤러 계층으로 로또 티켓 정보를 전달하는 DTO
 * 도메인 객체(Lotto)를 노출하지 않고 필요한 데이터만 전달
 */
public class LottoTicketDto {
    private final List<Integer> numbers;

    public LottoTicketDto(List<Integer> numbers) {
        this.numbers = List.copyOf(numbers);  // 불변성 유지
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}