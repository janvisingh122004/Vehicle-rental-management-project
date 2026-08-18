package src;

public class Bike extends Vehicle {
    public Bike(String vehicleId, String brand, String model,
                String registrationNumber, double rentalPricePerDay, boolean available) {
        super(vehicleId, brand, model, registrationNumber, rentalPricePerDay, available);
    }

    @Override
    public String getVehicleType() { return "Bike"; }

    @Override
    public String getDetails() {
        return String.format("Bike: %s %s | ID: %s | Reg: %s | Price: Rs.%.2f/day | Status: %s",
                getBrand(), getModel(), getVehicleId(), getRegistrationNumber(),
                getRentalPricePerDay(), isAvailable() ? "Available" : "Rented");
    }
}
