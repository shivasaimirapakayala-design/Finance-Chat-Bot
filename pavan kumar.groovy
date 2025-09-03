package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private GraniteService graniteService;

    @PostMapping("/authenticate")
    public Map<String, Object> authenticate(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        boolean success = authenticationService.authenticateUser(username, password);

        return Map.of("success", success);
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String userMessage = body.get("message");

        String reply = graniteService.generateReply("User asked: " + userMessage +
                "\nRespond as a personal finance assistant.");

        return Map.of("reply", reply);
    }
}
