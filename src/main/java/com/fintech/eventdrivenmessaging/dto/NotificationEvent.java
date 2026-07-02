package com.fintech.eventdrivenmessaging.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationEvent {

        private String eventId;

        private String recipient;

        private String type;

        private String message;

        private String createdAt;
    }

