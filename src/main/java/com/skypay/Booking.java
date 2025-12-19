package com.skypay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Booking {
    // Explicit snapshot names used by a junior developer style
    private int userId;
    private int userBalanceSnapshot;
    private int roomNumber;
    private RoomType roomTypeSnapshot;
    private int pricePerNightSnapshot;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int totalBookingPrice;
    private long createdTimestampMillis;

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Booking(int userId,
                   int userBalanceSnapshot,
                   int roomNumber,
                   RoomType roomTypeSnapshot,
                   int pricePerNightSnapshot,
                   LocalDate checkInDate,
                   LocalDate checkOutDate,
                   int totalBookingPrice) {
        this.userId = userId;
        this.userBalanceSnapshot = userBalanceSnapshot;
        this.roomNumber = roomNumber;
        this.roomTypeSnapshot = roomTypeSnapshot;
        this.pricePerNightSnapshot = pricePerNightSnapshot;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalBookingPrice = totalBookingPrice;
        this.createdTimestampMillis = System.currentTimeMillis();
    }

    public int getUserId() { return userId; }
    public int getUserBalanceSnapshot() { return userBalanceSnapshot; }
    public int getRoomNumber() { return roomNumber; }
    public RoomType getRoomTypeSnapshot() { return roomTypeSnapshot; }
    public int getPricePerNightSnapshot() { return pricePerNightSnapshot; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public int getTotalBookingPrice() { return totalBookingPrice; }
    public long getCreatedTimestampMillis() { return createdTimestampMillis; }

    @Override
    public String toString() {
        return "Booking{" +
                "userId=" + userId +
                ", userBalanceSnapshot=" + userBalanceSnapshot +
                ", roomNumber=" + roomNumber +
                ", roomTypeSnapshot=" + roomTypeSnapshot +
                ", pricePerNightSnapshot=" + pricePerNightSnapshot +
                ", checkIn=" + checkInDate.format(DATE_FORMAT) +
                ", checkOut=" + checkOutDate.format(DATE_FORMAT) +
                ", totalBookingPrice=" + totalBookingPrice +
                '}';
    }
}
