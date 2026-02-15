package com.sky.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.retry.RejectAndDontRequeueRecoverer;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.backoff.ExponentialBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * RabbitMQ configuration for order notifications (production-oriented).
 * - Durable main queue with dead-letter exchange (DLQ) for failed messages.
 * - Consumer retry with backoff, then reject to DLQ.
 * - Producer send retry with exponential backoff.
 */
@Configuration
public class RabbitMQConfiguration {

    public static final String ORDER_NOTIFICATION_EXCHANGE = "sky.order.notification.exchange";
    public static final String ORDER_NOTIFICATION_QUEUE = "sky.order.notification.queue";
    public static final String ORDER_NOTIFICATION_ROUTING_KEY = "order.notification";

    /** Dead letter exchange and queue for failed messages */
    public static final String ORDER_NOTIFICATION_DLX = "sky.order.notification.dlx";
    public static final String ORDER_NOTIFICATION_DLQ = "sky.order.notification.dlq";
    public static final String ORDER_NOTIFICATION_DLQ_ROUTING_KEY = "order.notification.dlq";

    @Bean
    public DirectExchange orderNotificationExchange() {
        return new DirectExchange(ORDER_NOTIFICATION_EXCHANGE, true, false);
    }

    @Bean
    public Queue orderNotificationQueue() {
        Map<String, Object> args = new HashMap<>();
        args.put("x-dead-letter-exchange", ORDER_NOTIFICATION_DLX);
        args.put("x-dead-letter-routing-key", ORDER_NOTIFICATION_DLQ_ROUTING_KEY);
        return new Queue(ORDER_NOTIFICATION_QUEUE, true, false, false, args);
    }

    @Bean
    public Binding orderNotificationBinding(Queue orderNotificationQueue,
                                            DirectExchange orderNotificationExchange) {
        return BindingBuilder.bind(orderNotificationQueue)
                .to(orderNotificationExchange)
                .with(ORDER_NOTIFICATION_ROUTING_KEY);
    }

    /** Dead letter exchange and queue */
    @Bean
    public DirectExchange orderNotificationDlx() {
        return new DirectExchange(ORDER_NOTIFICATION_DLX, true, false);
    }

    @Bean
    public Queue orderNotificationDlq() {
        return new Queue(ORDER_NOTIFICATION_DLQ, true);
    }

    @Bean
    public Binding orderNotificationDlqBinding(Queue orderNotificationDlq,
                                              DirectExchange orderNotificationDlx) {
        return BindingBuilder.bind(orderNotificationDlq)
                .to(orderNotificationDlx)
                .with(ORDER_NOTIFICATION_DLQ_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /** Producer: retry 3 times with exponential backoff when send fails */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter jsonMessageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter);
        RetryTemplate retryTemplate = new RetryTemplate();
        ExponentialBackOffPolicy backOff = new ExponentialBackOffPolicy();
        backOff.setInitialInterval(500);
        backOff.setMultiplier(2.0);
        backOff.setMaxInterval(5000);
        retryTemplate.setBackOffPolicy(backOff);
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(3);
        retryTemplate.setRetryPolicy(retryPolicy);
        template.setRetryTemplate(retryTemplate);
        return template;
    }

    /** Consumer: retry 3 times with backoff, then send to DLQ (RejectAndDontRequeueRecoverer) */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter jsonMessageConverter) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jsonMessageConverter);
        factory.setAcknowledgeMode(AcknowledgeMode.AUTO);
        RetryTemplate retryTemplate = new RetryTemplate();
        ExponentialBackOffPolicy backOff = new ExponentialBackOffPolicy();
        backOff.setInitialInterval(1000);
        backOff.setMultiplier(2.0);
        backOff.setMaxInterval(10000);
        retryTemplate.setBackOffPolicy(backOff);
        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(3);
        retryTemplate.setRetryPolicy(retryPolicy);
        factory.setAdviceChain(
                RetryInterceptorBuilder
                        .stateless()
                        .retryOperations(retryTemplate)
                        .recoverer(new RejectAndDontRequeueRecoverer())
                        .build()
        );
        return factory;
    }
}
