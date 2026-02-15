package com.sky.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Message payload for async order notifications via RabbitMQ.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderNotificationMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Order id */
    private Long orderId;

    /** Order number (e.g. for display) */
    private String orderNumber;

    /** Order status (see Orders constants) */
    private Integer status;

    /** User id (recipient) */
    private Long userId;

    /** Notification type: NEW_ORDER, CONFIRMED, DELIVERY, COMPLETED, CANCELLED, etc. */
    private String notificationType;

    /** Short message for push/display */
    private String message;

    /** Event time */
    private LocalDateTime eventTime;
}
