package com.fintech.eventdrivenmessaging.events.consumer;

import com.fintech.eventdrivenmessaging.config.RabbitMQConfig;
import com.fintech.eventdrivenmessaging.dto.NotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationConsumer {

        @RabbitListener(queues = RabbitMQConfig.QUEUE)
        public void consume(NotificationEvent event) {

            log.info("Received Event : {}", event.getEventId());

            switch (event.getType()) {

                case "EMAIL":
                    sendEmail(event);
                    break;

                case "SMS":
                    sendSms(event);
                    break;

                default:
                    log.warn("Unsupported notification type");
            }
        }

        private void sendEmail(NotificationEvent event) {
            log.info("Sending email to {}", event.getRecipient());
        }

        private void sendSms(NotificationEvent event) {
            log.info("Sending SMS to {}", event.getRecipient());
        }
    }