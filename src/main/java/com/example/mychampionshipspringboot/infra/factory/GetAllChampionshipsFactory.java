package com.example.mychampionshipspringboot.infra.factory;

import com.example.mychampionshipspringboot.application.usecase.GetAllChampionships;
import com.example.mychampionshipspringboot.infra.repository.ChampionshipRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GetAllChampionshipsFactory {

    @Bean
    public GetAllChampionships getAllChampionships(ChampionshipRepository championshipRepository) {
        return new GetAllChampionships(championshipRepository);
    }
}
