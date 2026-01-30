package com.example.mychampionshipspringboot.infra.presenter;

import java.time.LocalDate;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import com.example.mychampionshipspringboot.domain.entity.Championship;
import org.springframework.stereotype.Component;

@Component
public class ChampionshipPresenter {

    public List<ChampionshipResponse> toResponse(List<Championship> championships) {
        return championships.stream()
                .map(ChampionshipPresenter::toResponse)
                .toList();
    }

    public static ChampionshipResponse toResponse(Championship championship) {
        return new ChampionshipResponse(
                championship.getId(),
                championship.getName(),
                championship.getSeason(),
                championship.getStartDate(),
                championship.getEndDate()
        );
    }

    @Schema(name = "ChampionshipResponse", description = "Championship response payload")
    public record ChampionshipResponse(
            @Schema(example = "1")
            Long id,
            @Schema(example = "Brasileirao")
            String name,
            @Schema(example = "2024")
            String season,
            @Schema(example = "2024-04-01")
            LocalDate startDate,
            @Schema(example = "2024-12-01")
            LocalDate endDate
    ) {
    }
}
