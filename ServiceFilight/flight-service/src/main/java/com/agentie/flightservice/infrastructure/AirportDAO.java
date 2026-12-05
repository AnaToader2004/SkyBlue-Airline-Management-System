package com.agentie.flightservice.infrastructure;

import com.agentie.flightservice.domain.Airport;
import com.agentie.flightservice.domain.DAOContracts.IAirportDAO;
import com.agentie.flightservice.infrastructure.entities.AirportEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class AirportDAO implements IAirportDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Airport> getAll() {

        List<AirportEntity> entities = entityManager
                .createQuery("FROM AirportEntity", AirportEntity.class)
                .getResultList();

        return entities.stream()
                .map(entity -> new Airport(
                        entity.getId(),
                        entity.getNume(),
                        entity.getOras(),
                        entity.getCodIata()
                ))
                .toList();
    }

    @Override
    public Airport getById(int id) {

        AirportEntity entity =
                entityManager.find(AirportEntity.class, id);

        if (entity == null) {
            return null;
        }

        return new Airport(
                entity.getId(),
                entity.getNume(),
                entity.getOras(),
                entity.getCodIata()
        );
    }

    @Override
    public void insert(Airport airport) {

        AirportEntity entity = new AirportEntity();

        entity.setNume(airport.getNume());
        entity.setOras(airport.getOras());
        entity.setCodIata(airport.getCodIata());

        entityManager.persist(entity);
    }

    @Override
    public void update(Airport airport) {

        AirportEntity entity =
                entityManager.find(AirportEntity.class, airport.getId());

        if (entity == null) {
            return;
        }

        entity.setNume(airport.getNume());
        entity.setOras(airport.getOras());
        entity.setCodIata(airport.getCodIata());

        entityManager.merge(entity);
    }

    @Override
    public void delete(int id) {

        AirportEntity entity =
                entityManager.find(AirportEntity.class, id);

        if (entity != null) {
            entityManager.remove(entity);
        }
    }
}