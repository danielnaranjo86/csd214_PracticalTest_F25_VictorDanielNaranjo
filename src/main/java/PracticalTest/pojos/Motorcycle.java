package PracticalTest.pojos;

public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle() {
    }

    public Motorcycle(Long id, String make, String model, int year, boolean hasSidecar) {
        super(id, make, model, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }
}
