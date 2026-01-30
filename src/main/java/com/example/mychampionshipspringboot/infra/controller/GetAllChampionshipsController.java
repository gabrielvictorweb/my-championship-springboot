package com.example.mychampionshipspringboot.infra.controller;

import com.example.mychampionshipspringboot.application.usecase.GetAllChampionships;
import com.example.mychampionshipspringboot.infra.presenter.ChampionshipPresenter;
import com.example.mychampionshipspringboot.infra.presenter.ChampionshipPresenter.ChampionshipResponse;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetAllChampionshipsController {

    private final GetAllChampionships getAllChampionships;
    private final ChampionshipPresenter championshipPresenter;

    public GetAllChampionshipsController(
            GetAllChampionships getAllChampionships,
            ChampionshipPresenter championshipPresenter
    ) {
        this.getAllChampionships = getAllChampionships;
        this.championshipPresenter = championshipPresenter;
    }

    @GetMapping("/championships")
    @Operation(summary = "List championships")
    @ApiResponse(
            responseCode = "200",
            description = "List of championships",
            content = @Content(
                    mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = ChampionshipResponse.class))
            )
    )
    public List<ChampionshipResponse> execute() {
        return championshipPresenter.toResponse(getAllChampionships.execute());
    }
}
