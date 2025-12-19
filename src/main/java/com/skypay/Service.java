package com.skypay;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;

public class Service {
    // junior-style explicit collection names
    private ArrayList<Room> roomList = new ArrayList<>();
    private ArrayList<User> userList = new ArrayList<>();
    private ArrayList<Booking> bookingList = new ArrayList<>();

    // Create or update room. Must not alter past bookings.
    public void setRoom(int roomNumber, RoomType roomType, int pricePerNight) {
        Room existingRoom = findRoomByNumber(roomNumber);
        if (existingRoom == null) {
            // add new at front to keep most-recent-first order
            roomList.add(0, new Room(roomNumber, roomType, pricePerNight));
        } else {
            existingRoom.setRoomType(roomType);
            existingRoom.setPricePerNight(pricePerNight);
        }
    }

    // Create or update user
    public void setUser(int userId, int balance) {
        User existingUser = findUserById(userId);
        if (existingUser == null) {
            userList.add(0, new User(userId, balance));
        } else {
            existingUser.setUserBalance(balance);
        }
    }

    public void bookRoom(int userId, int roomNumber, Date checkInDate, Date checkOutDate) {
        User foundUser = findUserById(userId);
        if (foundUser == null) throw new IllegalArgumentException("User not found: " + userId);

        Room foundRoom = findRoomByNumber(roomNumber);
        if (foundRoom == null) throw new IllegalArgumentException("Room not found: " + roomNumber);

        LocalDate checkInDateLocal = convertDateToLocalDate(checkInDate);
        LocalDate checkOutDateLocal = convertDateToLocalDate(checkOutDate);

        if (!checkInDateLocal.isBefore(checkOutDateLocal)) {
            throw new IllegalArgumentException("Invalid dates: check-in must be before check-out");
        }

        long numberOfNights = ChronoUnit.DAYS.between(checkInDateLocal, checkOutDateLocal);
        if (numberOfNights <= 0) throw new IllegalArgumentException("Invalid date range");

        // check availability
        for (Booking existingBooking : bookingList) {
            if (existingBooking.getRoomNumber() != roomNumber) continue;
            LocalDate existingBookingStart = existingBooking.getCheckInDate();
            LocalDate existingBookingEnd = existingBooking.getCheckOutDate();
            // overlap if start < otherEnd && otherStart < end
            if (checkInDateLocal.isBefore(existingBookingEnd) && existingBookingStart.isBefore(checkOutDateLocal)) {
                throw new IllegalArgumentException("Room " + roomNumber + " is not available for the given period");
            }
        }

        int totalBookingPrice = (int) (numberOfNights * foundRoom.getPricePerNight());

        if (foundUser.getUserBalance() < totalBookingPrice) {
            throw new IllegalArgumentException("User " + userId + " has insufficient balance");
        }

        // Deduct balance immediately
        foundUser.setUserBalance(foundUser.getUserBalance() - totalBookingPrice);

        // Create booking snapshot using current data
        Booking newBooking = new Booking(
                foundUser.getUserId(),
                foundUser.getUserBalance(), // snapshot of balance after booking
                foundRoom.getRoomNumber(),
                foundRoom.getRoomType(),
                foundRoom.getPricePerNight(),
                checkInDateLocal,
                checkOutDateLocal,
                totalBookingPrice
        );

        bookingList.add(0, newBooking); // most-recent-first
    }

    public void printAll() {
        System.out.println("Rooms:");
        for (Room roomItem : roomList) {
            System.out.println(" - " + roomItem.toString());
        }

        System.out.println("\nBookings:");
        for (Booking bookingItem : bookingList) {
            System.out.println(" - " + bookingItem.toString());
        }
    }

    public void printAllUsers() {
        System.out.println("Users:");
        for (User userItem : userList) {
            System.out.println(" - " + userItem.toString());
        }
    }

    // Helpers
    private Room findRoomByNumber(int roomNumber) {
        for (Room r : roomList) {
            if (r.getRoomNumber() == roomNumber) return r;
        }
        return null;
    }

    private User findUserById(int userId) {
        for (User u : userList) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    private LocalDate convertDateToLocalDate(Date date) {
        if (date == null) throw new IllegalArgumentException("Date cannot be null");
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
