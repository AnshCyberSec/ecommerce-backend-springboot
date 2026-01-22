package com.ecom.product.dto.request;

import lombok.Data;

@Data
public class ProductRequestDto {
    private String name;
    private String description;
    private String imgUrl;
    private Double price;

    private Long categoryId;
}
