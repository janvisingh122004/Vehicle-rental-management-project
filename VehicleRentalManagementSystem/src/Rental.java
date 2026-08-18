package src;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private String rentalId;
    private String customerId;
    private String vehicleId;
    private LocalDate rentalDate;
    private LocalDate expectedReturnDate;
    private LocalDate actualReturnDate;
    private int rentalDays;
    private double dailyRate;
    private double totalCost;
    private boolean returned;

    private static final double LATE_FINE_PER_DAY = 200.0;

    public Rental(String rentalId, String customerId, String vehicleId,
                  LocalDate rentalDate, int rentalDays, double dailyRate) {
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.rentalDate = rentalDate;
        this.rentalDays = rentalDays;
        this.expectedReturnDate = rentalDate.plusDays(rentalDays);
        this.dailyRate = dailyRate;
        this.totalCost = dailyRate * rentalDays;
        this.returned = false;
        this.actualReturnDate = null;
    }

    public Rental(String rentalId, String customerId, String vehicleId,
                  LocalDate rentalDate, LocalDate expectedReturnDate,
                  LocalDate actualReturnDate, int rentalDays,
                  double dailyRate, double totalCost, boolean returned) {
        this.rentalId = rentalId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.rentalDate = rentalDate;
        this.expectedReturnDate = expectedReturnDate;
        this.actualReturnDate = actualReturnDate;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
        this.totalCost = totalCost;
        this.returned = returned;
    }

    public double processReturn(LocalDate returnDate) {
        this.actualReturnDate = returnDate;
        this.returned = true;
        long overdueDays = ChronoUnit.DAYS.between(expectedReturnDate, returnDate);
        if (overdueDays > 0) {
            double fine = overdueDays * LATE_FINE_PER_DAY;
            this.totalCost = (dailyRate * rentalDays) + fine;
        } else {
            this.totalCost = dailyRate * rentalDays;
        }
        return this.totalCost;
    }

    public long getOverdueDays() {
        if (actualReturnDate == null) return 0;
        long overdue = ChronoUnit.DAYS.between(expectedReturnDate, actualReturnDate);
        return Math.max(0, overdue);
    }

    public double getLateFine() { return getOverdueDays() * LATE_FINE_PER_DAY; }
    public String getRentalId() { return rentalId; }
    public String getCustomerId() { return customerId; }
    public String getVehicleId() { return vehicleId; }
    public LocalDate getRentalDate() { return rentalDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public int getRentalDays() { return rentalDays; }
    public double getDailyRate() { return dailyRate; }
    public double getTotalCost() { return totalCost; }
    public boolean isReturned() { return returned; }
    public static double getLateFinePerDay() { return LATE_FINE_PER_DAY; }

    @Override
    public String toString() {
        String status = returned ? "Returned" : "Active";
        String returnInfo = returned ?
                " | Returned: " + actualReturnDate : " | Expected Return: " + expectedReturnDate;
        return String.format("[%s] Customer: %s | Vehicle: %s | From: %s%s | Cost: Rs.%.2f | %s",
                rentalId, customerId, vehicleId, rentalDate, returnInfo, totalCost, status);
    }

    public String toFileString() {
        String actualReturn = (actualReturnDate != null) ? actualReturnDate.toString() : "null";
        return String.join("|",
                rentalId, customerId, vehicleId,
                rentalDate.toString(), expectedReturnDate.toString(), actualReturn,
                String.valueOf(rentalDays), String.valueOf(dailyRate),
                String.valueOf(totalCost), String.valueOf(returned));
    }
}
