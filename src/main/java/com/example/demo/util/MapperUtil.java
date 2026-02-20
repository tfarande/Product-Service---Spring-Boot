package com.example.demo.util;

import com.example.demo.dto.response.ProductResponseDto;
import com.example.demo.entity.Product;

public final class MapperUtil {

    // 🔒 Prevent object creation
    private MapperUtil() {
    }

    // ✅ Entity → DTO mapping
    public static ProductResponseDto toProductResponse(Product product) {

        if (product == null) {
            return null;
        }

        return ProductResponseDto.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdOn(product.getCreatedOn())
                .build();
    }
}
