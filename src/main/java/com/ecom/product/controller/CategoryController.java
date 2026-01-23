package com.ecom.product.controller;

import com.ecom.product.dto.request.CategoryRequestDto;
import com.ecom.product.dto.response.CategoryResponseDto;
import com.ecom.product.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto dto){
       CategoryResponseDto response =   categoryService.createCategory(dto);

       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<CategoryResponseDto>> getAllCategories(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size){
       Pageable pageable =  PageRequest.of(page,size);

      Page<CategoryResponseDto> response =  categoryService.getAllCategories(pageable);
      return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<CategoryResponseDto> getCategoryById(@PathVariable Long id){
       CategoryResponseDto response = categoryService.getCategoryById(id);
       return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryResponseDto> updateCategory(@PathVariable Long id,@RequestBody CategoryRequestDto dto){
       CategoryResponseDto response =  categoryService.updateCategory(id,dto);
       return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Category Deleted Successfully");
    }
}
