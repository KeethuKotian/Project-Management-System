package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.Responce.AuthResponse;
import com.project1.projectmanagementsystem.Requests.LoginRequest;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserAuthService {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private CustomUserDetailService customUserDetailService;
    @Autowired
    private SubscriptionService subscriptionService;

    //signup service
    public ResponseEntity<AuthResponse> Signup(User user) throws Exception {
        User isUserPresent = userRepo.findByEmail(user.getEmail());
        if (isUserPresent != null){
            throw new Exception("Email already exists with another account");
        }
        User createdUser=new User();
        createdUser.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        createdUser.setEmail(user.getEmail());
        createdUser.setFullName(user.getFullName());

        User savedUser=userRepo.save(createdUser);


        String jwt = jwtService.generateToken(user.getEmail());
        AuthResponse res=new AuthResponse();
        res.setMsg("Registration success");
        res.setJwt(jwt);



        //create free subscription
        subscriptionService.createSubscription(savedUser);

        return new ResponseEntity<>(res,HttpStatus.CREATED);
    }

    //Login service
    public ResponseEntity<AuthResponse> login(LoginRequest loginRequest) {
        Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
             loginRequest.getEmail(),loginRequest.getPassword()));
        if(authenticate.isAuthenticated()){
            String jwt = jwtService.generateToken(loginRequest.getEmail());
            AuthResponse res=new AuthResponse();
            res.setMsg("Login success!");
            res.setJwt(jwt);

            return new ResponseEntity<>(res,HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }





}



//    private Authentication authenticate(String email, String password) {
//        UserDetails userDetails=customUserDetailService.loadUserByUsername(email);
//        if(userDetails==null){
//            throw new BadCredentialsException("Invalid email");
//        }
//        if(!bCryptPasswordEncoder.matches(password,userDetails.getPassword())){
//            throw new BadCredentialsException("Invalid password");
//        }
//        return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
//    }
//}
