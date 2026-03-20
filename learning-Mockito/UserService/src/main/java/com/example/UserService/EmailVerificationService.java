package com.example.UserService;


import com.example.UserService.model.User;

public interface EmailVerificationService {
    void scheduleEmailConfirmation(User user);
}
