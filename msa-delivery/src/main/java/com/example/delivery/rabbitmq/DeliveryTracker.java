package com.example.delivery.rabbitmq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.*;

@Slf4j
@Component
public class DeliveryTracker {
    //큐의 메시지를 수신
    @RabbitListener(queues = "${order.queue}")
    public void receiveMessage(Map<String, String> map) {
        log.info("메시지 큐에서 받은값:" + map.toString());
    }
}
