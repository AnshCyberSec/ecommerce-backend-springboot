package com.ecom.product.service;

import com.ecom.product.dto.request.ProductRequestDto;
import com.ecom.product.dto.response.ProductResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto dto);

    Page<ProductResponseDto> getProductByCategoryId(Long categoryId, Pageable pageable);

    Page<ProductResponseDto> getAllProducts(Pageable pageable);

    Page<ProductResponseDto> searchProduct(String keyword, Pageable pageable);

    ProductResponseDto updateProduct(Long productId, ProductResponseDto dto);

    void deleteProduct(Long productId);
}
