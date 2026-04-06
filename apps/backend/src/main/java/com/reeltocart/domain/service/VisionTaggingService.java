package com.reeltocart.domain.service;

import com.reeltocart.domain.model.Video;
import com.reeltocart.domain.model.VisionCandidate;

import java.util.List;

public interface VisionTaggingService {
    List<VisionCandidate> analyzeVideo(Video video);
}
