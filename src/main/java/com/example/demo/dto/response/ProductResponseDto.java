package com.example.demo.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ProductResponseDto {
    private int id;
    private String productName;
    private LocalDateTime createdOn;
}

