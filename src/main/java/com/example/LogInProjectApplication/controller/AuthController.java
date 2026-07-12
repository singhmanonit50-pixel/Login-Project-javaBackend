package com.example.LogInProjectApplication.controller;

import com.example.LogInProjectApplication.entity.User;
import com.example.LogInProjectApplication.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        try {

            User savedUser = authService.registerUser(user);

            return new ResponseEntity<>(
                    savedUser,
                    HttpStatus.CREATED
            );

        } catch (Exception e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
    }


    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {

        List<User> users = authService.getAllUsers();

        return new ResponseEntity<>(users, HttpStatus.OK);

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        try {

            authService.loginUser(user);

            return new ResponseEntity<>(
                    "Login Successfully",
                    HttpStatus.OK

            );

        } catch (Exception e) {

            return new ResponseEntity<>(
                    e.getMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
    }
}