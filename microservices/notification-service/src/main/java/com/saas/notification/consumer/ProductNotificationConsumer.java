package com.saas.notification.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductNotificationConsumer {

    @KafkaListener(topics = "product-notifications", groupId = "notification-group")
    public void consume(String message) {
        log.info("Received notification event: {}", message);
        // Logic to send email/SMS would go here
    }
}
