package com.sky.mq;

import com.sky.config.RabbitMQConfiguration;
import com.sky.dto.OrderNotificationMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Sends order notification messages to RabbitMQ for async processing.
 * Inject this where order status changes (e.g. OrderService) and call send().
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class OrderNotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    /**
     * Publish an order notification message to the order notification queue.
     *
     * @param message order notification payload
     */
    public void send(OrderNotificationMessage message) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitMQConfiguration.ORDER_NOTIFICATION_EXCHANGE,
                    RabbitMQConfiguration.ORDER_NOTIFICATION_ROUTING_KEY,
                    message
            );
            log.info("Order notification sent: orderId={}, type={}", message.getOrderId(), message.getNotificationType());
        } catch (Exception e) {
            log.error("Failed to send order notification: orderId={}", message.getOrderId(), e);
        }
    }
}
