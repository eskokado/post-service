package com.eskcti.post_service.messaging.config;

import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_DLQ;
import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_QUEUE;
import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_RESULT_DLQ;
import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_RESULT_QUEUE;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

  @Bean
  Queue postProcessingQueue() {
    return QueueBuilder.durable(POST_PROCESSING_QUEUE)
        .deadLetterExchange("")
        .deadLetterRoutingKey(POST_PROCESSING_DLQ)
        .build();
  }

  @Bean
  Queue postProcessingDlq() {
    return QueueBuilder.durable(POST_PROCESSING_DLQ).build();
  }

  @Bean
  Queue postProcessingResultQueue() {
    return QueueBuilder.durable(POST_PROCESSING_RESULT_QUEUE)
        .deadLetterExchange("")
        .deadLetterRoutingKey(POST_PROCESSING_RESULT_DLQ)
        .build();
  }

  @Bean
  Queue postProcessingResultDlq() {
    return QueueBuilder.durable(POST_PROCESSING_RESULT_DLQ).build();
  }

  @Bean
  Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
    return new Jackson2JsonMessageConverter();
  }

  @Bean
  RabbitTemplate rabbitTemplate(
      ConnectionFactory connectionFactory,
      Jackson2JsonMessageConverter messageConverter) {
    RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
    rabbitTemplate.setMessageConverter(messageConverter);
    return rabbitTemplate;
  }
}
