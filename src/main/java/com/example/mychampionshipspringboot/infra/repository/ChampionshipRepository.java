package com.example.mychampionshipspringboot.infra.repository;

import com.example.mychampionshipspringboot.application.gateway.ChampionshipGateway;
import com.example.mychampionshipspringboot.domain.entity.Championship;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ChampionshipRepository implements ChampionshipGateway {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Championship> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Championship.class, id));
    }

    @Override
    public Championship save(Championship championship) {
        if (championship.getId() == null) {
            entityManager.persist(championship);
            return championship;
        }
        return entityManager.merge(championship);
    }

    @Override
    public void deleteById(Long id) {
        Championship championship = entityManager.find(Championship.class, id);
        if (championship != null) {
            entityManager.remove(championship);
        }
    }

    @Override
    public Championship update(Long id, Championship championship) {
        if (entityManager.find(Championship.class, id) == null) {
            throw new EntityNotFoundException("Championship not found: " + id);
        }
        championship.setId(id);
        return entityManager.merge(championship);
    }

    @Override
    public List<Championship> findAll() {
        TypedQuery<Championship> query = entityManager.createQuery(
                "select c from Championship c",
                Championship.class
        );
        return query.getResultList();
    }
}
