package com.gtt.service;

import com.gtt.entity.Users;
import com.gtt.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public ResponseEntity<?> saveUser(Users user)
    {
        try
        {
            Users savedUser = userRepo.save(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Unable to save the record");
        }
    }

    public ResponseEntity login(String username, String password)
    {
        try {
            Users user = userRepo.findByUsernameAndPassword(username, password);
            if(user!=null)
            {
                return ResponseEntity.ok("Login Successfull");
            }
            else
            {
                return ResponseEntity.badRequest().body("Invalid Login Credentials");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Something Went Wrong");
        }
    }
}
