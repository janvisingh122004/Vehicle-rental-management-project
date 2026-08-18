package src;

public class Car extends Vehicle {
    public Car(String vehicleId, String brand, String model,
               String registrationNumber, double rentalPricePerDay, boolean available) {
        super(vehicleId, brand, model, registrationNumber, rentalPricePerDay, available);
    }

    @Override
    public String getVehicleType() { return "Car"; }

    @Override
    public String getDetails() {
        return String.format("Car: %s %s | ID: %s | Reg: %s | Price: Rs.%.2f/day | Status: %s",
                getBrand(), getModel(), getVehicleId(), getRegistrationNumber(),
                getRentalPricePerDay(), isAvailable() ? "Available" : "Rented");
    }
}
