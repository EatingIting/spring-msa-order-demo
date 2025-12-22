package com.example.user.component;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
public class UserController {

    @PostMapping("/api/user/login")
    public ResponseEntity<Map<String, String>> login(@RequestParam("id") String id,
                                                    @RequestParam("pw") String pw) {
        String token = UUID.randomUUID().toString();
        return new ResponseEntity<>( Map.of("token", token) , HttpStatus.OK);
    }
}
