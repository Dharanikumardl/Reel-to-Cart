package com.reeltocart.domain.model;

import java.time.Instant;
import java.util.UUID;

public record Product(
        UUID id,
        UUID shopId,
        String shopifyProductId,
        String title,
        String imageUrl,
        String handle,
        Instant updatedAt
) {
}
