package com.example.LogInProjectApplication.service;

import com.example.LogInProjectApplication.entity.User;
import com.example.LogInProjectApplication.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired

    private UserRepository userRepository;

    public User registerUser(User user){

        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        if(userRepository.existsByUsername(user.getUsername())){
            throw new RuntimeException("Username already exists");
        }

        User savedUser = userRepository.save(user);

        return savedUser;

    }
    public User loginUser(User user) {
        User userInDb = userRepository.findByEmail(user.getEmail());

        if(userInDb == null){
            throw new RuntimeException("User not found");
        }
        if(!userInDb.getPassword().equals(user.getPassword())){
            throw new RuntimeException("Incorrect password");
        }
        return userInDb;
    }
}

