package com.example.order.component;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    @GetMapping("/api/order/hello")
    public ResponseEntity<String> hello() {
        return new ResponseEntity<>("Order hello", HttpStatus.OK);
    }

    @PostMapping("/api/order")
    public ResponseEntity<String> order(@RequestBody Order order) {
        return new ResponseEntity<>("Order successful", HttpStatus.OK);
    }

}




