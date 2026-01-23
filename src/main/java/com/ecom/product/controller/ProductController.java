package com.ecom.product.controller;

import com.ecom.product.dto.request.ProductRequestDto;
import com.ecom.product.dto.response.ProductResponseDto;
import com.ecom.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductRequestDto dto){
       ProductResponseDto responseDto =  productService.createProduct(dto);
       return ResponseEntity
               .status(HttpStatus.CREATED)
               .body(responseDto);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Page<ProductResponseDto>> getProductByCategory(@PathVariable Long categoryId,
             @RequestParam(defaultValue = "0") int page,
             @RequestParam(defaultValue = "5") int size){

       Pageable pageable =  PageRequest.of(page,size);

      Page<ProductResponseDto> response =  productService.getProductByCategoryId(categoryId,pageable);

      return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size,@RequestParam(defaultValue = "id") String sortBy,@RequestParam(defaultValue = "asc") String direction){

        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable =  PageRequest.of(page,size,sort);

        Page<ProductResponseDto> response = productService.getAllProducts(pageable);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponseDto>> searchProducts(@RequestParam String keyword,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size,@RequestParam(defaultValue = "id") String sortBy,@RequestParam(defaultValue = "asc") String direction){

       Sort sort =  direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                :Sort.by(sortBy).ascending();

       Pageable pageable = PageRequest.of(page,size,sort);

       Page<ProductResponseDto> response = productService.searchProduct(keyword,pageable);

       return ResponseEntity.ok(response);

    }


    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id,@RequestBody ProductResponseDto dto){
       ProductResponseDto response =  productService.updateProduct(id,dto);

       return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);

        return ResponseEntity.ok("Product Deleted Successfully");

    }
}
