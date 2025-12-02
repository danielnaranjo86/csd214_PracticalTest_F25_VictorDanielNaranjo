package PracticalTest.services;

import PracticalTest.entities.CarEntity;
import PracticalTest.entities.MotorcycleEntity;
import PracticalTest.entities.VehicleEntity;
import PracticalTest.repositories.Repository;

import java.util.List;
import java.util.Optional;

public class VehicleService {

    private final Repository<VehicleEntity> repository;

    public VehicleService(Repository<VehicleEntity> repository) {
        this.repository = repository;
    }

    // CREATE

    public VehicleEntity createCar(String make, String model, int year, int numDoors) {
        CarEntity car = new CarEntity();
        car.setMake(make);
        car.setModel(model);
        car.setYear(year);
        car.setNumDoors(numDoors);
        return repository.save(car);
    }

    public VehicleEntity createMotorcycle(String make, String model, int year, boolean hasSidecar) {
        MotorcycleEntity moto = new MotorcycleEntity();
        moto.setMake(make);
        moto.setModel(model);
        moto.setYear(year);
        moto.setHasSidecar(hasSidecar);
        return repository.save(moto);
    }

    // READ

    public List<VehicleEntity> getAll() {
        return repository.findAll();
    }

    public Optional<VehicleEntity> getById(Long id) {
        return repository.findById(id);
    }

    // UPDATE

    public VehicleEntity save(VehicleEntity entity) {
        return repository.save(entity);
    }

    // DELETE

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
