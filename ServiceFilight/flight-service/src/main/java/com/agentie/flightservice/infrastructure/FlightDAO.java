package com.agentie.flightservice.infrastructure;

import com.agentie.flightservice.domain.Flight;
import com.agentie.flightservice.domain.DAOContracts.IFlightDAO;
import com.agentie.flightservice.infrastructure.entities.FlightEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class FlightDAO implements IFlightDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Flight> getAll() {

        List<Flight> flights = new ArrayList<>();

        try {

            List<FlightEntity> entities =
                    entityManager
                            .createQuery(
                                    "FROM FlightEntity",
                                    FlightEntity.class
                            )
                            .getResultList();

            for (FlightEntity entity : entities) {

                flights.add(entity.toFlight());
            }

        } catch (Exception e) {

            return new ArrayList<>();
        }

        return flights;
    }

    @Override
    public Flight getById(int id) {

        try {

            FlightEntity entity =
                    entityManager.find(FlightEntity.class, id);

            if (entity == null) {
                return null;
            }

            return entity.toFlight();

        } catch (Exception e) {

            return null;
        }
    }

    @Override
    public List<Flight> getByRoute(
            String plecare,
            String sosire,
            LocalDate data
    ) {

        List<Flight> flights = new ArrayList<>();

        try {

            List<FlightEntity> entities =
                    entityManager.createQuery("""
                SELECT f
                FROM FlightEntity f
                WHERE LOWER(f.aeroportPlecare.nume) = LOWER(:plecare)
                AND LOWER(f.aeroportSosire.nume) = LOWER(:sosire)
                """, FlightEntity.class)
                            .setParameter("plecare", plecare)
                            .setParameter("sosire", sosire)
                            .getResultList();

            for (FlightEntity entity : entities) {

                flights.add(entity.toFlight());
            }

        } catch (Exception e) {

            return new ArrayList<>();
        }

        return flights;
    }

    @Override
    public boolean insert(Flight flight) {

        try {

            FlightEntity entity =
                    new FlightEntity(flight);

            entityManager.persist(entity);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Flight flight) {

        try {

            FlightEntity entity =
                    new FlightEntity(flight);

            entityManager.merge(entity);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {

        try {

            FlightEntity entity =
                    entityManager.find(FlightEntity.class, id);

            if (entity == null) {
                return false;
            }

            entityManager.remove(entity);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}