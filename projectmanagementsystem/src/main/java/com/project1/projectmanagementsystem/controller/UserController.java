package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.Responce.AuthResponse;
import com.project1.projectmanagementsystem.Requests.LoginRequest;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//@CrossOrigin
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserAuthService userService;

    //signup new user
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUp(@RequestBody User user) throws Exception {
        return userService.Signup(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest){
        return userService.login(loginRequest);
    }
}
