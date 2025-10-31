
package com.example.userservice.dto;

import javax.validation.constraints.NotBlank;

/**
 * DTO for login.
 */
public class LoginRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
