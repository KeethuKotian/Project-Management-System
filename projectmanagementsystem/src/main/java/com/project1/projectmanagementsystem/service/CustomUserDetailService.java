package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.CustomUserDetail;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user=userRepo.findByEmail(email);
        if(user == null){
            System.out.println("user not found");
            throw new UsernameNotFoundException("user not found with email"+email);
        }
        return new CustomUserDetail(user);
    }
}
