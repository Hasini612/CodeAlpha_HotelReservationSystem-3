# CodeAlpha Hotel Reservation System

A console-based Java application developed for CodeAlpha Java Programming Task 4.

## Features
- Display the room inventory.
- Search available rooms by category: Standard, Deluxe, Suite.
- Book a room after entering guest details.
- Calculate the total price based on room rate and number of nights.
- Simulate payment (no real money is charged).
- View a reservation using its reservation ID.
- Display all reservations.
- Cancel a confirmed reservation.
- Save reservation information in `data/reservations.txt`.

## Technologies
- Java
- Object-Oriented Programming (classes, objects, encapsulation)
- ArrayList
- Java file handling (read/write text file)
- IntelliJ IDEA

## Requirements
- JDK 17 or later recommended.
- IntelliJ IDEA or another Java IDE.

## How to run in IntelliJ IDEA
1. Open IntelliJ IDEA.
2. Select **Open** and choose this project folder.
3. Open `src/Main.java`.
4. Run the `main` method using the green Run icon.
5. Use the numbered menu in the Run console.

## How to run using Terminal
From the project root folder:

```bash
javac -d out src/*.java
java -cp out Main
```

## Data storage
Reservations are stored in `data/reservations.txt`. The file is created automatically when the application starts or when a reservation is saved. Do not delete it if you want to keep your saved sample bookings.

## Sample room prices
- Standard: Rs. 1,500 per night
- Deluxe: Rs. 2,500 per night
- Suite: Rs. 4,000 per night

These are sample project prices, not actual hotel rates.

## Important note
The payment step is only a demonstration. It does not connect to a bank, payment gateway, or real transaction service.
