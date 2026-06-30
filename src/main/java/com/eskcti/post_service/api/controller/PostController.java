package com.eskcti.post_service.api.controller;

import com.eskcti.post_service.api.model.PostInput;
import com.eskcti.post_service.api.model.PostOutput;
import com.eskcti.post_service.api.model.PostSummariesPageOutput;
import com.eskcti.post_service.service.PostService;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

  private final PostService postService;

  @PostMapping
  public ResponseEntity<PostOutput> create(@Valid @RequestBody PostInput input) {
    PostOutput output = postService.create(input);
    return ResponseEntity.status(HttpStatus.CREATED).body(output);
  }

  @GetMapping("/{postId}")
  public ResponseEntity<PostOutput> findById(@PathVariable UUID postId) {
    return ResponseEntity.ok(postService.findById(postId));
  }

  @GetMapping
  public ResponseEntity<PostSummariesPageOutput> list(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size) {
    return ResponseEntity.ok(postService.list(PageRequest.of(page, size)));
  }
}
