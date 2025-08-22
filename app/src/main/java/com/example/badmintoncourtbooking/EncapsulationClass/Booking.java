package com.example.badmintoncourtbooking.EncapsulationClass;

public class Booking {

    private String duringTime;
    boolean isSelected = false;

    public Booking() {}

    public Booking(String duringTime) {
        this.duringTime = duringTime;
    }

    public String getDuringTime() {
        return duringTime;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
