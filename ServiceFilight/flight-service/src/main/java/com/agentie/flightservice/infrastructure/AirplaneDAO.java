package com.agentie.flightservice.infrastructure;

import com.agentie.flightservice.domain.Airplane;
import com.agentie.flightservice.domain.DAOContracts.IAirplaneDAO;
import com.agentie.flightservice.infrastructure.entities.AirplaneEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class AirplaneDAO implements IAirplaneDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Airplane> getAll() {

        List<Airplane> airplanes = new ArrayList<>();

        try {

            List<AirplaneEntity> entities =
                    entityManager
                            .createQuery(
                                    "FROM AirplaneEntity",
                                    AirplaneEntity.class
                            )
                            .getResultList();

            for (AirplaneEntity entity : entities) {

                airplanes.add(entity.toAirplane());
            }

        } catch (Exception e) {

            return new ArrayList<>();
        }

        return airplanes;
    }

    @Override
    public Airplane getById(int id) {

        try {

            AirplaneEntity entity =
                    entityManager.find(AirplaneEntity.class, id);

            if (entity == null) {
                return null;
            }

            return entity.toAirplane();

        } catch (Exception e) {

            return null;
        }
    }

    @Override
    public boolean insert(Airplane airplane) {

        try {

            AirplaneEntity entity =
                    new AirplaneEntity(airplane);

            entityManager.persist(entity);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    @Override
    public boolean update(Airplane airplane) {

        try {

            AirplaneEntity entity =
                    new AirplaneEntity(airplane);

            entityManager.merge(entity);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    @Override
    public boolean delete(int id) {

        try {

            AirplaneEntity entity =
                    entityManager.find(AirplaneEntity.class, id);

            if (entity == null) {
                return false;
            }

            entityManager.remove(entity);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}