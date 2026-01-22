package com.ecom.product.service;

import com.ecom.product.dto.request.CategoryRequestDto;
import com.ecom.product.dto.response.CategoryResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto dto);

    Page<CategoryResponseDto> getAllCategories(Pageable pageable);

    CategoryResponseDto getCategoryById(Long id);

    CategoryResponseDto updateCategory(Long id,CategoryRequestDto dto);

    void deleteCategory(Long id);
}
