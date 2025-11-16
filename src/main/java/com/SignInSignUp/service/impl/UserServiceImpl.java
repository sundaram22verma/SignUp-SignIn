package com.SignInSignUp.service.impl;

import com.SignInSignUp.entities.User;
import com.SignInSignUp.repository.UserRepository;
import com.SignInSignUp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already exists!";
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully!";
    }

    @Override
    public boolean loginUser(String email, String password) {
        return userRepository.findByEmail(email)
                .map(savedUser -> passwordEncoder.matches(password, savedUser.getPassword()))
                .orElse(false);
    }
}
