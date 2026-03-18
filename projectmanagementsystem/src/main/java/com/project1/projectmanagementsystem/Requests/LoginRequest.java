package com.project1.projectmanagementsystem.Requests;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
