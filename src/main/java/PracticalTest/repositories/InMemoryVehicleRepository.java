package PracticalTest.repositories;

import PracticalTest.entities.VehicleEntity;

import java.util.*;

public class InMemoryVehicleRepository implements Repository<VehicleEntity> {

    private final Map<Long, VehicleEntity> store = new HashMap<>();
    private long idCounter = 1L;

    @Override
    public Optional<VehicleEntity> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<VehicleEntity> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public VehicleEntity save(VehicleEntity entity) {
        if (entity.getId() == null) {
            entity.setId(idCounter++);
        }
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
