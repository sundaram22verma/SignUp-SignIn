package com.SignInSignUp.service;

import com.SignInSignUp.entities.User;

public interface UserService {
    String registerUser(User user);
    boolean loginUser(String email, String password);
}
