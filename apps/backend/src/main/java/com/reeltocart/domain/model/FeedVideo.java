package com.reeltocart.domain.model;

import java.util.UUID;

public record FeedVideo(
        UUID feedId,
        UUID videoId,
        Integer sortOrder
) {
}
