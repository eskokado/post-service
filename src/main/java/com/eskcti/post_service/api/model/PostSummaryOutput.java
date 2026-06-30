package com.eskcti.post_service.api.model;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostSummaryOutput {
  private String id;
  private String title;
  private String summary;
  private String author;
}
