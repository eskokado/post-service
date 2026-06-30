package com.eskcti.post_service.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostOutput {
  private String id;
  private String title;
  private String body;
  private String author;
  private Integer wordCount;
  private Double calculatedValue;
}
