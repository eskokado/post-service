package com.eskcti.post_service.messaging.producer;

import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_QUEUE;

import com.eskcti.post_service.messaging.dto.PostProcessingMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PostProcessingProducer {

  private final RabbitTemplate rabbitTemplate;

  public void send(PostProcessingMessage message) {
    rabbitTemplate.convertAndSend(POST_PROCESSING_QUEUE, message);
    log.info("Sent post {} to processing queue", message.getPostId());
  }
}
