package src;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class RentalSystem {
    private List<Vehicle> vehicles;
    private List<Customer> customers;
    private List<Rental> rentals;
    private Map<String, Vehicle> vehicleMap;
    private Map<String, Customer> customerMap;
    private FileManager fileManager;
    private Scanner scanner;
    private int vehicleCounter;
    private int customerCounter;
    private int rentalCounter;

    public RentalSystem() {
        this.fileManager = new FileManager();
        this.scanner = new Scanner(System.in);
        this.vehicles = fileManager.loadVehicles();
        this.customers = fileManager.loadCustomers();
        this.rentals = fileManager.loadRentals();

        this.vehicleMap = new HashMap<>();
        for (Vehicle v : vehicles) vehicleMap.put(v.getVehicleId(), v);

        this.customerMap = new HashMap<>();
        for (Customer c : customers) customerMap.put(c.getCustomerId(), c);

        this.vehicleCounter = calculateCounter(vehicles.stream().map(Vehicle::getVehicleId).toList(), "V");
        this.customerCounter = calculateCounter(customers.stream().map(Customer::getCustomerId).toList(), "C");
        this.rentalCounter = calculateCounter(rentals.stream().map(Rental::getRentalId).toList(), "R");
    }

    private int calculateCounter(List<String> ids, String prefix) {
        int max = 0;
        for (String id : ids) {
            try {
                int num = Integer.parseInt(id.substring(prefix.length()));
                if (num > max) max = num;
            } catch (NumberFormatException | StringIndexOutOfBoundsException e) { }
        }
        return max + 1;
    }

    public void run() {
        System.out.println("\n========================================");
        System.out.println("   VEHICLE RENTAL MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("Data loaded successfully.");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> vehicleManagementMenu();
                case 2 -> customerManagementMenu();
                case 3 -> rentVehicle();
                case 4 -> returnVehicle();
                case 5 -> viewActiveRentals();
                case 6 -> viewRentalHistory();
                case 7 -> searchVehicleMenu();
                case 8 -> {
                    saveAllData();
                    System.out.println("\nData saved. Thank you for using the system. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-8.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n========================================");
        System.out.println("              MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Vehicle Management");
        System.out.println("2. Customer Management");
        System.out.println("3. Rent Vehicle");
        System.out.println("4. Return Vehicle");
        System.out.println("5. View Active Rentals");
        System.out.println("6. View Rental History");
        System.out.println("7. Search Vehicle");
        System.out.println("8. Exit");
        System.out.println("----------------------------------------");
    }

    private void vehicleManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Vehicle Management ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View All Vehicles");
            System.out.println("4. Show Available Vehicles");
            System.out.println("5. Back to Main Menu");
            int choice = readIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> removeVehicle();
                case 3 -> viewAllVehicles();
                case 4 -> showAvailableVehicles();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice. Please enter 1-5.");
            }
        }
    }

    private void addVehicle() {
        System.out.println("\n--- Add New Vehicle ---");
        System.out.println("Select vehicle type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        int typeChoice = readIntInput("Enter type (1 or 2): ");
        if (typeChoice != 1 && typeChoice != 2) {
            System.out.println("Invalid vehicle type.");
            return;
        }
        System.out.print("Enter brand: ");
        String brand = scanner.nextLine().trim();
        if (brand.isEmpty()) { System.out.println("Brand cannot be empty."); return; }

        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();
        if (model.isEmpty()) { System.out.println("Model cannot be empty."); return; }

        System.out.print("Enter registration number: ");
        String regNo = scanner.nextLine().trim();
        if (regNo.isEmpty()) { System.out.println("Registration number cannot be empty."); return; }

        double price = readDoubleInput("Enter rental price per day (Rs.): ");
        if (price <= 0) { System.out.println("Price must be positive."); return; }

        String vehicleId = "V" + String.format("%03d", vehicleCounter++);
        Vehicle vehicle = (typeChoice == 1)
                ? new Car(vehicleId, brand, model, regNo, price, true)
                : new Bike(vehicleId, brand, model, regNo, price, true);

        vehicles.add(vehicle);
        vehicleMap.put(vehicleId, vehicle);
        saveAllData();
        System.out.println("Vehicle added successfully: " + vehicle);
    }

    private void removeVehicle() {
        System.out.print("\nEnter Vehicle ID to remove: ");
        String id = scanner.nextLine().trim().toUpperCase();
        Vehicle vehicle = vehicleMap.get(id);
        if (vehicle == null) { System.out.println("Vehicle not found with ID: " + id); return; }
        if (!vehicle.isAvailable()) { System.out.println("Cannot remove vehicle. It is currently rented out."); return; }
        vehicles.remove(vehicle);
        vehicleMap.remove(id);
        saveAllData();
        System.out.println("Vehicle removed: " + vehicle);
    }

    private void viewAllVehicles() {
        if (vehicles.isEmpty()) { System.out.println("\nNo vehicles in the system."); return; }
        System.out.println("\n--- All Vehicles (" + vehicles.size() + ") ---");
        for (Vehicle v : vehicles) System.out.println("  " + v);
    }

    private void showAvailableVehicles() {
        List<Vehicle> available = vehicles.stream().filter(Vehicle::isAvailable).toList();
        if (available.isEmpty()) { System.out.println("\nNo vehicles currently available."); return; }
        System.out.println("\n--- Available Vehicles (" + available.size() + ") ---");
        for (Vehicle v : available) System.out.println("  " + v);
    }

    private void searchVehicleMenu() {
        System.out.println("\n--- Search Vehicle ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Type (Car/Bike)");
        System.out.println("3. Back");
        int choice = readIntInput("Enter your choice: ");
        switch (choice) {
            case 1 -> searchVehicleById();
            case 2 -> searchVehicleByType();
            case 3 -> { }
            default -> System.out.println("Invalid choice.");
        }
    }

    private void searchVehicleById() {
        System.out.print("Enter Vehicle ID: ");
        String id = scanner.nextLine().trim().toUpperCase();
        Vehicle vehicle = vehicleMap.get(id);
        if (vehicle == null) System.out.println("No vehicle found with ID: " + id);
        else System.out.println("\n" + vehicle.getDetails());
    }

    private void searchVehicleByType() {
        System.out.print("Enter type (Car/Bike): ");
        String type = scanner.nextLine().trim();
        if (!type.equalsIgnoreCase("Car") && !type.equalsIgnoreCase("Bike")) {
            System.out.println("Invalid type. Enter 'Car' or 'Bike'.");
            return;
        }
        List<Vehicle> results = vehicles.stream()
                .filter(v -> v.getVehicleType().equalsIgnoreCase(type)).toList();
        if (results.isEmpty()) System.out.println("No vehicles found of type: " + type);
        else {
            System.out.println("\n--- " + type + "s (" + results.size() + ") ---");
            for (Vehicle v : results) System.out.println("  " + v);
        }
    }

    private void customerManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Customer Management ---");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Back to Main Menu");
            int choice = readIntInput("Enter your choice: ");
            switch (choice) {
                case 1 -> addCustomer();
                case 2 -> viewAllCustomers();
                case 3 -> searchCustomerById();
                case 4 -> back = true;
                default -> System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
    }

    private void addCustomer() {
        System.out.println("\n--- Add New Customer ---");
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine().trim();
        if (phone.isEmpty()) { System.out.println("Phone number cannot be empty."); return; }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) { System.out.println("Email cannot be empty."); return; }

        String customerId = "C" + String.format("%03d", customerCounter++);
        Customer customer = new Customer(customerId, name, phone, email);
        customers.add(customer);
        customerMap.put(customerId, customer);
        saveAllData();
        System.out.println("Customer added successfully: " + customer);
    }

    private void viewAllCustomers() {
        if (customers.isEmpty()) { System.out.println("\nNo customers in the system."); return; }
        System.out.println("\n--- All Customers (" + customers.size() + ") ---");
        for (Customer c : customers) System.out.println("  " + c);
    }

    private void searchCustomerById() {
        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine().trim().toUpperCase();
        Customer customer = customerMap.get(id);
        if (customer == null) System.out.println("No customer found with ID: " + id);
        else System.out.println("\n" + customer);
    }

    private void rentVehicle() {
        System.out.println("\n--- Rent a Vehicle ---");
        List<Vehicle> available = vehicles.stream().filter(Vehicle::isAvailable).toList();
        if (available.isEmpty()) { System.out.println("No vehicles are currently available for rent."); return; }
        if (customers.isEmpty()) { System.out.println("No customers in the system. Please add a customer first."); return; }

        System.out.println("\nAvailable Vehicles:");
        for (Vehicle v : available) System.out.println("  " + v);

        System.out.print("\nEnter Vehicle ID to rent: ");
        String vehicleId = scanner.nextLine().trim().toUpperCase();
        Vehicle vehicle = vehicleMap.get(vehicleId);
        if (vehicle == null) { System.out.println("Vehicle not found with ID: " + vehicleId); return; }
        if (!vehicle.isAvailable()) { System.out.println("This vehicle is not available. It is currently rented out."); return; }

        System.out.println("\nCustomers:");
        for (Customer c : customers) System.out.println("  " + c);

        System.out.print("\nEnter Customer ID: ");
        String customerId = scanner.nextLine().trim().toUpperCase();
        Customer customer = customerMap.get(customerId);
        if (customer == null) { System.out.println("Customer not found with ID: " + customerId); return; }

        int days = readIntInput("Enter number of rental days: ");
        if (days <= 0) { System.out.println("Rental days must be at least 1."); return; }

        String rentalId = "R" + String.format("%03d", rentalCounter++);
        LocalDate today = LocalDate.now();
        double dailyRate = vehicle.getRentalPricePerDay();
        Rental rental = new Rental(rentalId, customerId, vehicleId, today, days, dailyRate);
        vehicle.setAvailable(false);
        rentals.add(rental);
        saveAllData();

        System.out.println("\n========================================");
        System.out.println("        RENTAL CONFIRMATION");
        System.out.println("========================================");
        System.out.println("Rental ID       : " + rentalId);
        System.out.println("Customer        : " + customer.getName() + " (" + customerId + ")");
        System.out.println("Vehicle         : " + vehicle.getBrand() + " " + vehicle.getModel() + " (" + vehicleId + ")");
        System.out.println("Rental Date     : " + today);
        System.out.println("Expected Return : " + rental.getExpectedReturnDate());
        System.out.println("Daily Rate      : Rs." + String.format("%.2f", dailyRate));
        System.out.println("Total Cost      : Rs." + String.format("%.2f", rental.getTotalCost()));
        System.out.println("========================================");
    }

    private void returnVehicle() {
        System.out.println("\n--- Return a Vehicle ---");
        List<Rental> activeRentals = rentals.stream().filter(r -> !r.isReturned()).toList();
        if (activeRentals.isEmpty()) { System.out.println("No active rentals to return."); return; }

        System.out.println("\nActive Rentals:");
        for (Rental r : activeRentals) System.out.println("  " + r);

        System.out.print("\nEnter Rental ID to return: ");
        String rentalId = scanner.nextLine().trim().toUpperCase();

        Rental rental = null;
        for (Rental r : rentals) {
            if (r.getRentalId().equals(rentalId)) { rental = r; break; }
        }
        if (rental == null) { System.out.println("Rental not found with ID: " + rentalId); return; }
        if (rental.isReturned()) { System.out.println("This rental has already been returned."); return; }

        System.out.print("Enter return date (YYYY-MM-DD) or press Enter for today: ");
        String dateInput = scanner.nextLine().trim();
        LocalDate returnDate;
        if (dateInput.isEmpty()) {
            returnDate = LocalDate.now();
        } else {
            try {
                returnDate = LocalDate.parse(dateInput);
                if (returnDate.isBefore(rental.getRentalDate())) {
                    System.out.println("Return date cannot be before rental date.");
                    return;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use YYYY-MM-DD.");
                return;
            }
        }

        double totalCost = rental.processReturn(returnDate);
        Vehicle vehicle = vehicleMap.get(rental.getVehicleId());
        if (vehicle != null) vehicle.setAvailable(true);
        saveAllData();

        System.out.println("\n========================================");
        System.out.println("         RETURN CONFIRMATION");
        System.out.println("========================================");
        System.out.println("Rental ID        : " + rental.getRentalId());
        System.out.println("Vehicle          : " + rental.getVehicleId());
        System.out.println("Rental Date      : " + rental.getRentalDate());
        System.out.println("Expected Return  : " + rental.getExpectedReturnDate());
        System.out.println("Actual Return    : " + returnDate);
        System.out.println("Rental Days      : " + rental.getRentalDays());
        System.out.println("Daily Rate       : Rs." + String.format("%.2f", rental.getDailyRate()));
        System.out.println("Base Cost        : Rs." + String.format("%.2f", rental.getDailyRate() * rental.getRentalDays()));
        long overdueDays = rental.getOverdueDays();
        if (overdueDays > 0) {
            System.out.println("Overdue Days     : " + overdueDays);
            System.out.println("Late Fine        : Rs." + String.format("%.2f", rental.getLateFine())
                    + " (" + overdueDays + " days x Rs." + String.format("%.2f", Rental.getLateFinePerDay()) + ")");
        } else {
            System.out.println("Overdue Days     : None (returned on time)");
        }
        System.out.println("TOTAL COST       : Rs." + String.format("%.2f", totalCost));
        System.out.println("========================================");
    }

    private void viewActiveRentals() {
        List<Rental> activeRentals = rentals.stream().filter(r -> !r.isReturned()).toList();
        if (activeRentals.isEmpty()) { System.out.println("\nNo active rentals."); return; }
        System.out.println("\n--- Active Rentals (" + activeRentals.size() + ") ---");
        for (Rental r : activeRentals) {
            Customer c = customerMap.get(r.getCustomerId());
            Vehicle v = vehicleMap.get(r.getVehicleId());
            String customerName = (c != null) ? c.getName() : "Unknown";
            String vehicleDesc = (v != null) ? v.getBrand() + " " + v.getModel() : "Unknown";
            System.out.println("  " + r.getRentalId() + " | " + customerName
                    + " | " + vehicleDesc + " (" + r.getVehicleId() + ")"
                    + " | From: " + r.getRentalDate()
                    + " | Due: " + r.getExpectedReturnDate()
                    + " | Rs." + String.format("%.2f", r.getTotalCost()));
        }
    }

    private void viewRentalHistory() {
        if (rentals.isEmpty()) { System.out.println("\nNo rental history."); return; }
        System.out.println("\n--- Rental History (" + rentals.size() + ") ---");
        for (Rental r : rentals) System.out.println("  " + r);
    }

    private void saveAllData() {
        fileManager.saveVehicles(vehicles);
        fileManager.saveCustomers(customers);
        fileManager.saveRentals(rentals);
    }

    private int readIntInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + input);
            return -1;
        }
    }

    private double readDoubleInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + input);
            return -1;
        }
    }
}
