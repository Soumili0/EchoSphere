package com.ecosphere.dto;

import com.ecosphere.entity.Notification;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationDto {
    private Long id;
    private String title;
    private String message;
    private Notification.NotificationType type;
    private String referenceType;
    private Long referenceId;
    private Boolean isRead;
    private LocalDateTime readAt;
    private Notification.Channel channel;
    private LocalDateTime createdAt;
}
