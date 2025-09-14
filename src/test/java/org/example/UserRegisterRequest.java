package org.example;

import java.util.Map;

public class UserRegisterRequest {

    private String email;
    private String password;
    private String name;

    public UserRegisterRequest(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setName(String name) { this.name = name; }

    public Map<String, Object> toMap() {
        return Map.of(
                "email", email,
                "password", password,
                "name", name
        );
    }
}
