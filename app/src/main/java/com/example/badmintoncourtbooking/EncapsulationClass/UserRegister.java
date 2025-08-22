package com.example.badmintoncourtbooking.EncapsulationClass;

public class UserRegister {

    private final String email, username, password, phone;

    public UserRegister(String email, String username, String password, String phone) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

}
