package src;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String VEHICLES_FILE = DATA_DIR + File.separator + "vehicles.txt";
    private static final String CUSTOMERS_FILE = DATA_DIR + File.separator + "customers.txt";
    private static final String RENTALS_FILE = DATA_DIR + File.separator + "rentals.txt";

    public FileManager() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public List<Vehicle> loadVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        File file = new File(VEHICLES_FILE);
        if (!file.exists()) return vehicles;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                Vehicle vehicle = parseVehicle(line);
                if (vehicle != null) vehicles.add(vehicle);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load vehicles file. Starting fresh.");
        }
        return vehicles;
    }

    public void saveVehicles(List<Vehicle> vehicles) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VEHICLES_FILE))) {
            for (Vehicle vehicle : vehicles) {
                writer.write(vehicle.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save vehicles to file.");
        }
    }

    private Vehicle parseVehicle(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 7) return null;
        try {
            String type = parts[0].trim();
            String id = parts[1].trim();
            String brand = parts[2].trim();
            String model = parts[3].trim();
            String regNo = parts[4].trim();
            double price = Double.parseDouble(parts[5].trim());
            boolean available = Boolean.parseBoolean(parts[6].trim());
            return switch (type) {
                case "Car" -> new Car(id, brand, model, regNo, price, available);
                case "Bike" -> new Bike(id, brand, model, regNo, price, available);
                default -> null;
            };
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public List<Customer> loadCustomers() {
        List<Customer> customers = new ArrayList<>();
        File file = new File(CUSTOMERS_FILE);
        if (!file.exists()) return customers;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                Customer customer = parseCustomer(line);
                if (customer != null) customers.add(customer);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load customers file. Starting fresh.");
        }
        return customers;
    }

    public void saveCustomers(List<Customer> customers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer customer : customers) {
                writer.write(customer.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save customers to file.");
        }
    }

    private Customer parseCustomer(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 4) return null;
        return new Customer(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim());
    }

    public List<Rental> loadRentals() {
        List<Rental> rentals = new ArrayList<>();
        File file = new File(RENTALS_FILE);
        if (!file.exists()) return rentals;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                Rental rental = parseRental(line);
                if (rental != null) rentals.add(rental);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load rentals file. Starting fresh.");
        }
        return rentals;
    }

    public void saveRentals(List<Rental> rentals) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RENTALS_FILE))) {
            for (Rental rental : rentals) {
                writer.write(rental.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save rentals to file.");
        }
    }

    private Rental parseRental(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 10) return null;
        try {
            String rentalId = parts[0].trim();
            String customerId = parts[1].trim();
            String vehicleId = parts[2].trim();
            LocalDate rentalDate = LocalDate.parse(parts[3].trim());
            LocalDate expectedReturn = LocalDate.parse(parts[4].trim());
            LocalDate actualReturn = parts[5].trim().equals("null") ? null : LocalDate.parse(parts[5].trim());
            int days = Integer.parseInt(parts[6].trim());
            double rate = Double.parseDouble(parts[7].trim());
            double cost = Double.parseDouble(parts[8].trim());
            boolean returned = Boolean.parseBoolean(parts[9].trim());
            return new Rental(rentalId, customerId, vehicleId, rentalDate,
                    expectedReturn, actualReturn, days, rate, cost, returned);
        } catch (Exception e) {
            return null;
        }
    }
}
