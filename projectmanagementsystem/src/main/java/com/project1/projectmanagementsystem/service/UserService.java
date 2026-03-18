package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.User;

import java.util.Optional;

public interface UserService {

    User findUserprofileByJwt(String jwt)throws Exception;

    User findUserByEmail(String email)throws Exception;

    User findUserById(Long userId)throws Exception;

    User updateUserProjectSize(User user,int number);

}
