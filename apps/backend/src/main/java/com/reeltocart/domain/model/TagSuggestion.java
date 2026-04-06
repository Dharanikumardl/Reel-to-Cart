package com.reeltocart.domain.model;

import com.reeltocart.domain.enums.TagSuggestionStatus;

import java.time.Instant;
import java.util.UUID;

public record TagSuggestion(
        UUID id,
        UUID videoId,
        Integer timestampSec,
        UUID productId,
        Double confidence,
        String bboxJson,
        TagSuggestionStatus status,
        Instant createdAt
) {
}
