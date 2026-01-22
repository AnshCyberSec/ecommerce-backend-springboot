package com.ecom.product.service.impl;

import com.ecom.product.dto.request.CategoryRequestDto;
import com.ecom.product.dto.response.CategoryResponseDto;
import com.ecom.product.exception.ResourceNotFoundException;
import com.ecom.product.mapper.CategoryMapper;
import com.ecom.product.model.Category;
import com.ecom.product.repository.CategoryRepository;
import com.ecom.product.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto dto) {
       Category category =  CategoryMapper.mapToCategory(dto);
       Category savedCategory =  categoryRepository.save(category);

       return CategoryMapper.mapToCategoryDto(savedCategory);
    }

    @Override
    public Page<CategoryResponseDto> getAllCategories(Pageable pageable) {
       Page<Category> categoryPage =  categoryRepository.findAll(pageable);

       Page<CategoryResponseDto> dtoPage =  categoryPage.map(category -> CategoryMapper.mapToCategoryDto(category));

       return  dtoPage;
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id) {
       Category category =  categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category id not found : " + id));

      Category response =  categoryRepository.save(category);
      return CategoryMapper.mapToCategoryDto(response);


    }


    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto) {
       Category category =  categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category Not Found with id: " + id));

       category.setName(dto.getName());

      Category updateCategory =  categoryRepository.save(category);
      return CategoryMapper.mapToCategoryDto(updateCategory);
    }

    @Override
    public void deleteCategory(Long id) {
       Category category =  categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        categoryRepository.delete(category);
    }
}
