package com.eskcti.post_service.service;

import com.eskcti.post_service.api.exception.PostNotFoundException;
import com.eskcti.post_service.api.model.PostInput;
import com.eskcti.post_service.api.model.PostOutput;
import com.eskcti.post_service.api.model.PostSummariesPageOutput;
import com.eskcti.post_service.api.model.PostSummaryOutput;
import com.eskcti.post_service.domain.Post;
import com.eskcti.post_service.domain.PostRepository;
import com.eskcti.post_service.messaging.dto.PostProcessingMessage;
import com.eskcti.post_service.messaging.dto.PostProcessingResultMessage;
import com.eskcti.post_service.messaging.producer.PostProcessingProducer;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PostService {

  private final PostRepository postRepository;
  private final PostProcessingProducer postProcessingProducer;

  @Transactional
  public PostOutput create(PostInput input) {
    UUID id = UUID.randomUUID();

    Post post = Post.builder()
        .id(id)
        .title(input.getTitle())
        .body(input.getBody())
        .author(input.getAuthor())
        .build();

    postRepository.save(post);

    PostProcessingMessage message = new PostProcessingMessage(id.toString(), input.getBody());
    postProcessingProducer.send(message);
    log.info("Post {} created and sent for processing", id);

    return toOutput(post);
  }

  @Transactional(readOnly = true)
  public PostOutput findById(UUID id) {
    Post post = postRepository.findById(id)
        .orElseThrow(() -> new PostNotFoundException(id));
    return toOutput(post);
  }

  @Transactional(readOnly = true)
  public PostSummariesPageOutput list(Pageable pageable) {
    Page<Post> page = postRepository.findAll(pageable);

    return PostSummariesPageOutput.builder()
        .page(page.getNumber())
        .size(page.getSize())
        .totalElements((int) page.getTotalElements())
        .totalPages(page.getTotalPages())
        .content(page.getContent().stream().map(this::toSummary).toList())
        .build();
  }

  @Transactional
  public void applyProcessingResult(PostProcessingResultMessage result) {
    UUID id = UUID.fromString(result.getPostId());

    Post post = postRepository.findById(id)
        .orElseThrow(() -> new PostNotFoundException(id));

    post.setWordCount(result.getWordCount());
    post.setCalculatedValue(result.getCalculatedValue());
    postRepository.save(post);

    log.info("Post {} updated with processing result: wordCount={}, calculatedValue={}",
        id, result.getWordCount(), result.getCalculatedValue());
  }

  private PostOutput toOutput(Post post) {
    return PostOutput.builder()
        .id(post.getId().toString())
        .title(post.getTitle())
        .body(post.getBody())
        .author(post.getAuthor())
        .wordCount(post.getWordCount())
        .calculatedValue(post.getCalculatedValue())
        .build();
  }

  private PostSummaryOutput toSummary(Post post) {
    return PostSummaryOutput.builder()
        .id(post.getId().toString())
        .title(post.getTitle())
        .summary(PostSummaryBuilder.build(post.getBody()))
        .author(post.getAuthor())
        .build();
  }
}
