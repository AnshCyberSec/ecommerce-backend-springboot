package com.ecom.product.mapper;

import com.ecom.product.dto.request.CategoryRequestDto;
import com.ecom.product.dto.response.CategoryResponseDto;
import com.ecom.product.model.Category;


public class CategoryMapper {
    public static CategoryResponseDto mapToCategoryDto(Category category){
        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }

    public  static  Category mapToCategory(CategoryRequestDto dto){
        Category category = new Category();
        category.setName(dto.getName());
        return category;
    }

}
