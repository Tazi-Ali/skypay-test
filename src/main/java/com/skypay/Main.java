package com.skypay;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Main {
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Service service = new Service();

        // 1. Create 3 rooms
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR_SUITE, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        // 2. Create 2 users
        service.setUser(1, 5000);
        service.setUser(2, 10000);

        // 3. Perform bookings in exact order
        // Helper to parse dates
        try {
            // User 1 books Room 2 from 30/06/2026 to 07/07/2026 (7 nights)
            service.bookRoom(1, 2, toDate("30/06/2026"), toDate("07/07/2026"));
            System.out.println("Booking 1 succeeded");
        } catch (Exception e) {
            System.out.println("Booking 1 failed: " + e.getMessage());
        }

        try {
            // User 1 books Room 2 from 07/07/2026 to 30/06/2026 (invalid)
            service.bookRoom(1, 2, toDate("07/07/2026"), toDate("30/06/2026"));
            System.out.println("Booking 2 succeeded");
        } catch (Exception e) {
            System.out.println("Booking 2 failed: " + e.getMessage());
        }

        try {
            // User 1 books Room 1 from 07/07/2026 to 08/07/2026 (1 night)
            service.bookRoom(1, 1, toDate("07/07/2026"), toDate("08/07/2026"));
            System.out.println("Booking 3 succeeded");
        } catch (Exception e) {
            System.out.println("Booking 3 failed: " + e.getMessage());
        }

        try {
            // User 2 books Room 1 from 07/07/2026 to 09/07/2026 (2 nights)
            service.bookRoom(2, 1, toDate("07/07/2026"), toDate("09/07/2026"));
            System.out.println("Booking 4 succeeded");
        } catch (Exception e) {
            System.out.println("Booking 4 failed: " + e.getMessage());
        }

        try {
            // User 2 books Room 3 from 07/07/2026 to 08/07/2026 (1 night)
            service.bookRoom(2, 3, toDate("07/07/2026"), toDate("08/07/2026"));
            System.out.println("Booking 5 succeeded");
        } catch (Exception e) {
            System.out.println("Booking 5 failed: " + e.getMessage());
        }

        // 4. Update room 1
        service.setRoom(1, RoomType.SUITE, 10000);

        // 5. Print
        System.out.println("\n--- System State ---\n");
        service.printAll();

        System.out.println();
        service.printAllUsers();
    }

    private static Date toDate(String s) {
        LocalDate ld = LocalDate.parse(s, DF);
        return Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}