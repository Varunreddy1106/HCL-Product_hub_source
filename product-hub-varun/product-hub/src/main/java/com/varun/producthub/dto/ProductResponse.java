package com.varun.producthub.dto;

import com.varun.producthub.entity.Product;
import java.math.BigDecimal;

public record ProductResponse(Long id, String title, BigDecimal price, String category, String description, String imageUrl) {
    public static ProductResponse from(Product p) { return new ProductResponse(p.getId(),p.getTitle(),p.getPrice(),p.getCategory(),p.getDescription(),p.getImageUrl()); }
}
