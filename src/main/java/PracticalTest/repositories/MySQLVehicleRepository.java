package PracticalTest.repositories;

import PracticalTest.entities.VehicleEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class MySQLVehicleRepository implements Repository<VehicleEntity> {

    private final EntityManagerFactory emf;

    public MySQLVehicleRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            VehicleEntity entity = em.find(VehicleEntity.class, id);
            return Optional.ofNullable(entity);
        } finally {
            em.close();
        }
    }

    @Override
    public List<VehicleEntity> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT v FROM VehicleEntity v", VehicleEntity.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public VehicleEntity save(VehicleEntity entity) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            VehicleEntity merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteById(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            VehicleEntity entity = em.find(VehicleEntity.class, id);
            if (entity != null) {
                em.remove(entity);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }
}
