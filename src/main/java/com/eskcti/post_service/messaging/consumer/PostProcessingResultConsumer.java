package com.eskcti.post_service.messaging.consumer;

import static com.eskcti.post_service.messaging.RabbitMqConstants.POST_PROCESSING_RESULT_QUEUE;

import com.eskcti.post_service.messaging.dto.PostProcessingResultMessage;
import com.eskcti.post_service.service.PostService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PostProcessingResultConsumer {

  private final PostService postService;

  @RabbitListener(queues = POST_PROCESSING_RESULT_QUEUE)
  public void consume(PostProcessingResultMessage message) {
    log.info("Received processing result for post {}", message.getPostId());
    postService.applyProcessingResult(message);
  }
}
