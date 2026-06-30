package com.eskcti.post_service.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostProcessingResultMessage {

  private String postId;
  private Integer wordCount;
  private Double calculatedValue;
}
