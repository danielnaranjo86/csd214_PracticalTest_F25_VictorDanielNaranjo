package PracticalTest;

import PracticalTest.entities.VehicleEntity;
import PracticalTest.repositories.InMemoryVehicleRepository;
import PracticalTest.repositories.MySQLVehicleRepository;
import PracticalTest.repositories.Repository;
import PracticalTest.services.VehicleService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Vehicle Inventory Management System ===");
        System.out.println("Select data source:");
        System.out.println("1. In-Memory");
        System.out.println("2. MySQL");
        System.out.print("Enter choice (1 or 2): ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid input. Defaulting to In-Memory.");
            choice = 1;
        }

        Repository<VehicleEntity> repository;
        EntityManagerFactory emf = null;

        if (choice == 2) {
            // MySQL (JPA) PracticalTest.repository
            emf = Persistence.createEntityManagerFactory("csd214_test_pu");
            repository = new MySQLVehicleRepository(emf);
            System.out.println("Using MySQL PracticalTest.repository.");
        } else {
            // In-Memory PracticalTest.repository
            repository = new InMemoryVehicleRepository();
            System.out.println("Using In-Memory PracticalTest.repository.");
        }

        VehicleService service = new VehicleService(repository);
        App app = new App(service);

        app.run();

        // Clean up
        if (emf != null && emf.isOpen()) {
            emf.close();
        }

        System.out.println("Application terminated. Goodbye.");
    }
}
