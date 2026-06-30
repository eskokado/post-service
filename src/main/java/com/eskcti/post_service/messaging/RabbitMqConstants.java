package com.eskcti.post_service.messaging;

public final class RabbitMqConstants {

  public static final String POST_PROCESSING_QUEUE = "text-processor-service.post-processing.v1.q";
  public static final String POST_PROCESSING_DLQ = "text-processor-service.post-processing.v1.dlq";

  public static final String POST_PROCESSING_RESULT_QUEUE = "post-service.post-processing-result.v1.q";
  public static final String POST_PROCESSING_RESULT_DLQ = "post-service.post-processing-result.v1.dlq";

  private RabbitMqConstants() {}
}
