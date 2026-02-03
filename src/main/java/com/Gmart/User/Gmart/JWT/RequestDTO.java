package com.Gmart.User.Gmart.JWT;

public class RequestDTO {
    private String username;
    private String password;

    public String getPassword() {
        return password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
