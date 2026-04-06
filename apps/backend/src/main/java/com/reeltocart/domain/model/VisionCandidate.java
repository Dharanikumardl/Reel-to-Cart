package com.reeltocart.domain.model;

public record VisionCandidate(
        int timestampSec,
        String label,
        double confidence
) {
}
