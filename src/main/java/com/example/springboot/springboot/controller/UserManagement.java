package com.example.springboot.springboot.controller;

import com.example.springboot.springboot.dto.CreateUser;
import com.example.springboot.springboot.dto.UserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/userManagement/user")
public class UserManagement {

    @PostMapping
    public ResponseEntity<UserDetails> createUser(@RequestBody CreateUser createUser){
        UserDetails userDetails = null; // TODO:
        return ResponseEntity.ok(userDetails);
    }

}
