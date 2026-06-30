package com.eskcti.post_service.api.model;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostSummariesPageOutput {
  private List<PostSummaryOutput> content;
  private Integer totalPages;
  private Integer totalElements;
  private Integer size;
  private Integer page;
}
