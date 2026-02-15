package com.sky.mq;

import com.sky.config.RabbitMQConfiguration;
import com.sky.dto.OrderNotificationMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Consumes order notification messages from RabbitMQ.
 * Handles them asynchronously (e.g. log, push to WebSocket, send SMS/email later).
 */
@Component
@Slf4j
public class OrderNotificationConsumer {

    @RabbitListener(queues = RabbitMQConfiguration.ORDER_NOTIFICATION_QUEUE)
    public void handleOrderNotification(OrderNotificationMessage message) {
        log.info("Order notification received: orderId={}, orderNumber={}, type={}, message={}",
                message.getOrderId(),
                message.getOrderNumber(),
                message.getNotificationType(),
                message.getMessage());

        // Async handling: e.g. push to WebSocket for admin/user, send SMS/email, etc.
        // Example: webSocketService.pushToUser(message.getUserId(), message);
    }
}
