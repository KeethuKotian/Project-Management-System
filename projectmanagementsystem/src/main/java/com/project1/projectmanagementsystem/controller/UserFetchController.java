package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//@CrossOrigin
@RequestMapping("/api/users")
public class UserFetchController {

    @Autowired
    private UserService userService;


    @GetMapping("/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String jwt) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

}
