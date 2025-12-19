package com.skypay;

public class User {
    // junior-style explicit names
    private int userId;
    private int userBalance;

    public User(int userId, int userBalance) {
        this.userId = userId;
        this.userBalance = userBalance;
    }

    public int getUserId() {
        return userId;
    }

    public int getUserBalance() {
        return userBalance;
    }

    public void setUserBalance(int userBalance) {
        this.userBalance = userBalance;
    }

    // Create a snapshot copy of the user
    public User copy() {
        return new User(this.userId, this.userBalance);
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userBalance=" + userBalance +
                '}';
    }
}
