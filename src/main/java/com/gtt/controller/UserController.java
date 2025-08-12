package com.gtt.controller;

import com.gtt.config.JwtUtil;
import com.gtt.entity.Users;
import com.gtt.service.UserService;
import jakarta.validation.Valid;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

//    @Autowired
//    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public UserController(AuthenticationManager authManager) {
        this.authenticationManager = authManager;
    }

    @PostMapping("/saveUser")
    public ResponseEntity<?> RegisterUser(@Valid @RequestBody Users user)
    {
        if(user.getUsername()==null || user.getUsername().isBlank())
        {
            return ResponseEntity.badRequest().body("Please Enter Username");
        } else if (user.getPassword()==null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body("Please Enter Password");
        }
        user.setCreatedDate(LocalDate.now());
        user.setModifiedDate(LocalDate.now());
        user.setStatus(1);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userService.saveUser(user);
    }

    //This is for normal login without jwt and spring security
//    @PostMapping("/login")
//    public ResponseEntity login(@RequestParam String username, @RequestParam String password)
//    {
//        return userService.login(username,password);
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users authRequest) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        final String token = jwtUtil.generateToken(authRequest.getUsername());
        return ResponseEntity.ok(token);
    }

}
