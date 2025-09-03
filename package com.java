package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    @Autowired
    private CloudantService cloudantService;

    public boolean authenticateUser(String username, String password) {
        return cloudantService.authenticateUser(username, password);
    }
}
