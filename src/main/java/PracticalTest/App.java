package PracticalTest;

import PracticalTest.entities.CarEntity;
import PracticalTest.entities.MotorcycleEntity;
import PracticalTest.entities.VehicleEntity;
import PracticalTest.services.VehicleService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {

    private final VehicleService service;
    private final Scanner scanner = new Scanner(System.in);

    public App(VehicleService service) {
        this.service = service;
    }

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter option: ");

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> listVehicles();
                case 3 -> updateVehicle();
                case 4 -> deleteVehicle();
                case 5 -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Add Vehicle");
        System.out.println("2. List All Vehicles");
        System.out.println("3. Update Vehicle");
        System.out.println("4. Delete Vehicle");
        System.out.println("5. Quit");
    }

    private void addVehicle() {
        System.out.println("\nAdd Vehicle");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");

        int type = readInt("Enter option: ");

        String make = readString("Enter make: ");
        String model = readString("Enter model: ");
        int year = readInt("Enter year: ");

        switch (type) {
            case 1 -> {
                int numDoors = readInt("Enter number of doors: ");
                service.createCar(make, model, year, numDoors);
                System.out.println("Car added.");
            }
            case 2 -> {
                boolean hasSidecar = readBoolean("Has sidecar? (y/n): ");
                service.createMotorcycle(make, model, year, hasSidecar);
                System.out.println("Motorcycle added.");
            }
            default -> System.out.println("Invalid vehicle type.");
        }
    }

    private void listVehicles() {
        System.out.println("\nAll Vehicles:");
        List<VehicleEntity> vehicles = service.getAll();

        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (VehicleEntity v : vehicles) {
            String type;
            String extra = "";
            if (v instanceof CarEntity car) {
                type = "Car";
                extra = "doors=" + car.getNumDoors();
            } else if (v instanceof MotorcycleEntity moto) {
                type = "Motorcycle";
                extra = "hasSidecar=" + moto.isHasSidecar();
            } else {
                type = "Unknown";
            }

            System.out.printf("ID=%d | %s %s %d | type=%s | %s%n",
                    v.getId(), v.getMake(), v.getModel(), v.getYear(), type, extra);
        }
    }

    private void updateVehicle() {
        System.out.println("\nUpdate Vehicle");
        long id = readLong("Enter vehicle ID to update: ");

        Optional<VehicleEntity> optional = service.getById(id);
        if (optional.isEmpty()) {
            System.out.println("Vehicle not found.");
            return;
        }

        VehicleEntity v = optional.get();

        String make = readString("Enter new make (" + v.getMake() + "): ");
        String model = readString("Enter new model (" + v.getModel() + "): ");
        int year = readInt("Enter new year (" + v.getYear() + "): ");

        if (!make.isBlank()) v.setMake(make);
        if (!model.isBlank()) v.setModel(model);
        v.setYear(year);

        if (v instanceof CarEntity car) {
            int doors = readInt("Enter new number of doors (" + car.getNumDoors() + "): ");
            car.setNumDoors(doors);
        } else if (v instanceof MotorcycleEntity moto) {
            boolean hasSidecar = readBoolean("Has sidecar? (y/n) currently " + moto.isHasSidecar() + ": ");
            moto.setHasSidecar(hasSidecar);
        }

        service.save(v);
        System.out.println("Vehicle updated.");
    }

    private void deleteVehicle() {
        System.out.println("\nDelete Vehicle");
        long id = readLong("Enter ID to delete: ");
        service.delete(id);
        System.out.println("Vehicle deleted (if it existed).");
    }

    // --- Helper input methods ---

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine();
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private long readLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine();
                return Long.parseLong(line);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private boolean readBoolean(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim().toLowerCase();
        return line.startsWith("y");
    }
}
