package lotto.dto;

import java.util.Map;

/**
 * 서비스 계층에서 컨트롤러 계층으로 로또 평가 결과를 전달하는 DTO
 * 도메인 객체(LottoRules enum)를 노출하지 않고 DTO 의 LottoRank enum 사용
 */
public class LottoResultDto {
    private final Map<LottoRank, Integer> rankStatistics;  // 등수 -> 개수
    private final double yieldRate;                         // 수익률

    public LottoResultDto(Map<LottoRank, Integer> rankStatistics, double yieldRate) {
        this.rankStatistics = rankStatistics;
        this.yieldRate = yieldRate;
    }

    public Map<LottoRank, Integer> getRankStatistics() {
        return rankStatistics;
    }

    public double getYieldRate() {
        return yieldRate;
    }
}