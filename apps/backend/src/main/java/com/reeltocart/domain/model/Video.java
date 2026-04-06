package com.reeltocart.domain.model;

import com.reeltocart.domain.enums.SourceType;
import com.reeltocart.domain.enums.VideoStatus;

import java.time.Instant;
import java.util.UUID;

public record Video(
        UUID id,
        UUID shopId,
        SourceType sourceType,
        String sourceUrl,
        VideoStatus status,
        Integer durationSec,
        Instant createdAt
) {
}
