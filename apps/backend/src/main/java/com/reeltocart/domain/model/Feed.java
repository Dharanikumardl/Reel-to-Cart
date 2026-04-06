package com.reeltocart.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Feed(
        UUID id,
        UUID shopId,
        String name,
        Instant createdAt
) {
}
