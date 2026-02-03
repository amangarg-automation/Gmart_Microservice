package com.Gmart.User.Gmart;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RequestDto {
    @NotBlank(message="Name Cannot be blank")
    private String name;
    @NotBlank(message="Username cannot be blank")
    private String username;
    @NotBlank(message="Password cannot be blank")
    @ValidPassword
    private String password;
    @Email(message="Email is not valid. Please Enter Valid email")
    @NotBlank(message = "Email cannot be blank")
    private String email;
    @NotBlank(message = "Mobile Number cannot be blank")
    @ValidMobile
    String mbile;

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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getMbile() {
        return mbile;
    }

    public void setMbile(String mbile) {
        this.mbile = mbile;
    }
}
