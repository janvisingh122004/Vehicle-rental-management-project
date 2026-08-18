package src;

public abstract class Vehicle {
    private String vehicleId;
    private String brand;
    private String model;
    private String registrationNumber;
    private double rentalPricePerDay;
    private boolean available;

    public Vehicle(String vehicleId, String brand, String model,
                   String registrationNumber, double rentalPricePerDay, boolean available) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.rentalPricePerDay = rentalPricePerDay;
        this.available = available;
    }

    public abstract String getVehicleType();
    public abstract String getDetails();

    public String getVehicleId() { return vehicleId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getRegistrationNumber() { return registrationNumber; }
    public double getRentalPricePerDay() { return rentalPricePerDay; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setRentalPricePerDay(double rentalPricePerDay) { this.rentalPricePerDay = rentalPricePerDay; }

    @Override
    public String toString() {
        return String.format("[%s] %s %s %s | Reg: %s | Rs.%.2f/day | %s",
                vehicleId, getVehicleType(), brand, model,
                registrationNumber, rentalPricePerDay,
                available ? "Available" : "Rented");
    }

    public String toFileString() {
        return String.join("|",
                getVehicleType(), vehicleId, brand, model,
                registrationNumber, String.valueOf(rentalPricePerDay),
                String.valueOf(available));
    }
}
