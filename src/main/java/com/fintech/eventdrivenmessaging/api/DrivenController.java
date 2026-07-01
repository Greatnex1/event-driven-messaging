package com.fintech.eventdrivenmessaging.api;

import com.fintech.eventdrivenmessaging.dto.NotificationEvent;
import com.fintech.eventdrivenmessaging.events.producer.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class DrivenController {

        private final NotificationProducer producer;

        @PostMapping
        public ResponseEntity<String> publish(
                @RequestBody NotificationEvent event) {

            producer.publish(event);

            return ResponseEntity.ok("Notification queued successfully");
        }
    }