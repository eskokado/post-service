package com.eskcti.post_service.service;

import java.util.Arrays;

public final class PostSummaryBuilder {

  private PostSummaryBuilder() {}

  public static String build(String body) {
    if (body == null || body.isBlank()) {
      return "";
    }

    String[] lines = body.split("\\R");
    int limit = Math.min(3, lines.length);
    return String.join("\n", Arrays.copyOfRange(lines, 0, limit));
  }
}
