package com.example.mychampionshipspringboot.application.gateway;

import com.example.mychampionshipspringboot.domain.entity.Championship;

import java.util.List;
import java.util.Optional;

public interface ChampionshipGateway {
    Optional<Championship> findById(Long id);

    Championship save(Championship championship);

    void deleteById(Long id);

    Championship update(Long id, Championship championship);

    List<Championship> findAll();
}
