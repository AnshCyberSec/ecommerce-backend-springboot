package com.ecom.product.mapper;

import com.ecom.product.dto.request.ProductRequestDto;
import com.ecom.product.dto.response.ProductResponseDto;
import com.ecom.product.model.Category;
import com.ecom.product.model.Product;

public class ProductMapper {

    public static ProductResponseDto mapToProductResponseDto(Product product){
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getImageUrl(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCategory().getName()

        );
    }

    public static Product mapToProduct(ProductRequestDto dto, Category category){
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setImageUrl(dto.getImgUrl());
        product.setPrice(dto.getPrice());

        product.setCategory(category);
        return product;
    }
}
