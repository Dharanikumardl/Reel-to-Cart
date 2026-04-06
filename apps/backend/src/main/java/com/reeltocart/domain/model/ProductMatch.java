package com.reeltocart.domain.model;

public record ProductMatch(
        Product product,
        int timestampSec,
        double confidence,
        String reason
) {
}
