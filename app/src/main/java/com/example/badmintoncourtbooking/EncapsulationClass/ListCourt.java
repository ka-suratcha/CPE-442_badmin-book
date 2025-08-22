package com.example.badmintoncourtbooking.EncapsulationClass;

public class ListCourt {

    private final int imageResource, color;
    private final String addressInfo, courtName, detail;

    public ListCourt(int imageResource, String courtName, String addressInfo, String detail, int color) {
        this.imageResource = imageResource;
        this.courtName = courtName;
        this.addressInfo = addressInfo;
        this.detail = detail;
        this.color = color;
    }

    public int getImageResource() {
        return imageResource;
    }

    public String getCourtName() {
        return courtName;
    }

    public String getAddressInfo() {
        return addressInfo;
    }

    public String getDetail() {
        return detail;
    }

    public int getColor() {
        return color;
    }

}
