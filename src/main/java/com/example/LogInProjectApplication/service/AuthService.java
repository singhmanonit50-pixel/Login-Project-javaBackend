package com.example.LogInProjectApplication.service;

import com.example.LogInProjectApplication.entity.User;
import com.example.LogInProjectApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");

        }

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );
        System.out.println("Registering new user with email: " + user.getEmail() + "and passwprd" + user.getPassword());

        return userRepository.save(user);
    }


    public User loginUser(User user) {

        User userInDb = userRepository.findByEmail(user.getEmail());

        if (userInDb == null) {
            throw new RuntimeException("User not found");

        }

        if (!passwordEncoder.matches(
                user.getPassword(),
                userInDb.getPassword()
        )) {
            throw new RuntimeException("Incorrect password");
        }


        return userInDb;
    }
}