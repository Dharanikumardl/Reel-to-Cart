package com.reeltocart.domain.service;

import com.reeltocart.domain.model.Product;
import com.reeltocart.domain.model.ProductMatch;
import com.reeltocart.domain.model.VisionCandidate;

import java.util.List;

public interface ProductMatcherService {
    List<ProductMatch> matchCandidatesToCatalog(List<VisionCandidate> candidates, List<Product> products);
}
