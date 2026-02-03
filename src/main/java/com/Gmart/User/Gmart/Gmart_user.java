package com.Gmart.User.Gmart;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Gmart_user {
@Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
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

    public Long getId() {
        return id;
    }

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

    public void setId(Long id) {
        this.id = id;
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
