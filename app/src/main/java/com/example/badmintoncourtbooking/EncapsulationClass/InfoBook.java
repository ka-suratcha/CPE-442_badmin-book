package com.example.badmintoncourtbooking.EncapsulationClass;

import java.util.ArrayList;

public class InfoBook {

    private final String username, location, court, date, hour, price;
    private final ArrayList<String> time;
    public  final boolean isBook;

    public InfoBook(String username, String location, String court, String date, ArrayList<String> time, String hour, String price, boolean isBook) {
        this.username = username;
        this.location = location;
        this.court = court;
        this.time = time;
        this.date = date;
        this.hour = hour;
        this.price = price;
        this.isBook = isBook;
    }

    public String getUsername() {
        return username;
    }

    public String getLocation() {
        return location;
    }

    public String getCourt() {
        return court;
    }

    public String getDate() {
        return date;
    }

    public String getHour() {
        return hour;
    }

    public String getPrice() {
        return price;
    }

    public ArrayList<String> getTime() {
        return time;
    }
}
