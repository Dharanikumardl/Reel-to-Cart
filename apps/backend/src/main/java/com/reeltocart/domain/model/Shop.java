package com.reeltocart.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Shop(
        UUID id,
        String shopDomain,
        String accessTokenEncrypted,
        Instant createdAt
) {
}
