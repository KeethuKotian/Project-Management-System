package com.project1.projectmanagementsystem.Responce;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private  String jwt;
    private  String msg;
}
