package com.example.mychampionshipspringboot.application.usecase;

import com.example.mychampionshipspringboot.application.gateway.ChampionshipGateway;
import com.example.mychampionshipspringboot.domain.entity.Championship;
import java.util.List;
import java.util.Objects;

public class GetAllChampionships {

    private final ChampionshipGateway championshipGateway;

    public GetAllChampionships(ChampionshipGateway championshipGateway) {
        this.championshipGateway = Objects.requireNonNull(championshipGateway, "championshipGateway");
    }

    public List<Championship> execute() {
        return championshipGateway.findAll();
    }
}
