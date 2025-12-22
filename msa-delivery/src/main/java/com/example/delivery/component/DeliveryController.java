package com.example.delivery.component;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeliveryController {

    @PostMapping("/api/delivery")
    public void deliver(@RequestParam("orderId") String orderId,
                        @RequestParam("address") String address) {

        System.out.println("orderId:" + orderId + ",address:" + address);
    }

}
