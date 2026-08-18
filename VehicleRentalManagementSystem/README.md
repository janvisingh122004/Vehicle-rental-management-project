# Vehicle Rental Management System

A console-based Java application for managing vehicles, customers, and rental transactions. This educational project demonstrates Java Object-Oriented Programming, Collections, File I/O, exception handling, and the Java Time API.

## Features

- Add, remove, view, and search cars and bikes
- Add, view, and search customers
- Rent available vehicles
- Return vehicles
- Automatic rental-cost calculation
- Late-return fine calculation
- Active rental and rental-history views
- File-based data persistence
- Input validation for common invalid inputs

## Technologies Used

- Java 17+
- OOP
- ArrayList and HashMap
- Java Streams
- Java File I/O
- `LocalDate` and `ChronoUnit`
- Windows batch script for easy execution

## OOP Concepts

- **Abstraction:** `Vehicle` is an abstract base class.
- **Inheritance:** `Car` and `Bike` extend `Vehicle`.
- **Polymorphism:** vehicle-specific `getVehicleType()` and `getDetails()` implementations.
- **Encapsulation:** fields are private and exposed through methods.

## Architecture

```text
User
  |
  v
Main
  |
  v
RentalSystem
  |------ Vehicle Management
  |------ Customer Management
  |------ Rental Management
  |
  v
FileManager
  |
  v
data/*.txt
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main` | Application entry point |
| `Vehicle` | Abstract vehicle model |
| `Car` | Car implementation |
| `Bike` | Bike implementation |
| `Customer` | Customer information |
| `Rental` | Rental transaction and cost/fine logic |
| `RentalSystem` | Menus and core business logic |
| `FileManager` | Loading and saving text-file data |

## Folder Structure

```text
VehicleRentalManagementSystem/
├── src/
│   ├── Main.java
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Bike.java
│   ├── Customer.java
│   ├── Rental.java
│   ├── RentalSystem.java
│   └── FileManager.java
├── data/
│   ├── vehicles.txt
│   ├── customers.txt
│   └── rentals.txt
├── README.md
├── .gitignore
└── run.bat
```

## How the Rental Process Works

1. Select an available vehicle.
2. Select an existing customer.
3. Enter the number of rental days.
4. The system calculates `daily rate × rental days`.
5. The vehicle becomes unavailable.
6. On return, the system calculates overdue days.
7. A late fine of Rs.200 per overdue day is added when applicable.
8. The vehicle becomes available again.

## Data Persistence

Data is stored as pipe-delimited text in the `data/` directory.

- `vehicles.txt` stores vehicle records.
- `customers.txt` stores customer records.
- `rentals.txt` stores rental records.

The application loads these files at startup and saves changes as they occur.

## Prerequisites

Install **Java 17 or later** and make sure both `java` and `javac` are available in your system PATH.

Check with:

```bash
java -version
javac -version
```

## Compile and Run

### Windows - Easy

Double-click:

```text
run.bat
```

### Manual

From the project root:

```bash
mkdir bin
javac -d bin src/*.java
java -cp bin src.Main
```

## Testing

1. Add a vehicle.
2. Add a customer.
3. Rent an available vehicle.
4. Try renting an unavailable vehicle.
5. Return a vehicle.
6. Try returning an already returned rental.
7. Search a vehicle by ID/type.
8. Search a customer by ID.
9. Exit and restart to verify persistence.
10. Enter invalid menu/numeric input.

## Future Improvements

- GUI using JavaFX or Swing
- MySQL/PostgreSQL database storage
- User authentication and roles
- PDF rental receipts
- Email due-date notifications
- Vehicle maintenance tracking

## Limitations

This is an educational console application. It uses simple text files instead of a database and is intended to demonstrate Java/OOP concepts rather than production deployment.

## Resume Description

**Vehicle Rental Management System | Java, OOP, Collections, File I/O**

Developed a console-based Java application to manage vehicles, customers, rentals, availability, rental costs, and late-return fines using OOP, Java Collections, File I/O, and the Java Time API.
