package PracticalTest.pojos;

public class Car extends Vehicle {

    private int numDoors;

    public Car() {
    }

    public Car(Long id, String make, String model, int year, int numDoors) {
        super(id, make, model, year);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    public void setNumDoors(int numDoors) {
        this.numDoors = numDoors;
    }
}
