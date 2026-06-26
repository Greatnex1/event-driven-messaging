package com.fintech.eventdrivenmessaging.events.producer;

import com.fintech.eventdrivenmessaging.config.RabbitMQConfig;
import com.fintech.eventdrivenmessaging.dto.NotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationProducer {

        private final RabbitTemplate rabbitTemplate;


        public void publish(NotificationEvent event) {

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY,
                    event
            );

            log.info("Notification event published==>: {}", event.getEventId());
        }
    }

