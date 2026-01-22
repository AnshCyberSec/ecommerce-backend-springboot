package com.ecom.product.service.impl;

import com.ecom.product.dto.request.ProductRequestDto;
import com.ecom.product.dto.response.ProductResponseDto;
import com.ecom.product.exception.ResourceNotFoundException;
import com.ecom.product.mapper.ProductMapper;
import com.ecom.product.model.Category;
import com.ecom.product.model.Product;
import com.ecom.product.repository.CategoryRepository;
import com.ecom.product.repository.ProductRepository;
import com.ecom.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
//import static sun.awt.image.MultiResolutionCachedImage.map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
       Category category =  categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(()-> new ResourceNotFoundException("Category not found with id: " + id));

       Product product =  ProductMapper.mapToProduct(dto,category);

      Product savedProduct =  productRepository.save(product);

      return ProductMapper.mapToProductResponseDto(savedProduct);
    }

    @Override
    public Page<ProductResponseDto> getProductByCategoryId(Long categoryId, Pageable pageable) {
           Category category =  categoryRepository.findById(categoryId)
                    .orElseThrow(()-> new ResourceNotFoundException("Category not found with id: " + categoryId));

          Page<Product> productPage =  productRepository.findByCategory(category,pageable);

         Page<ProductResponseDto> responsePage =  productPage.map(ProductMapper::mapToProductResponseDto);

         return responsePage;


    }

    @Override
    public Page<ProductResponseDto> getAllProducts(Pageable pageable) {
       Page<Product> productPage =  productRepository.findAll(pageable);

      Page<ProductResponseDto> response =  productPage.map(ProductMapper::mapToProductResponseDto);

      return response;
    }

    @Override
    public Page<ProductResponseDto> searchProduct(String keyword, Pageable pageable) {
       Page<Product> productPage =  productRepository.findByNameContainingIgnoreCase(keyword,pageable);

      Page<ProductResponseDto> response =  productPage.map(ProductMapper::mapToProductResponseDto);

      return response;
    }

    @Override
    public ProductResponseDto updateProduct(Long productId, ProductResponseDto dto) {
       Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ResourceNotFoundException("Product not Found with id: " + id));

       if(!product.getCategory().getId().equals(dto.getCategoryId())){
           Category category = categoryRepository.findById(dto.getCategoryId())
                   .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + dto.getCategoryId()));


           product.setCategory(category);
       }

      product.setName(dto.getName());
       product.setDescription(dto.getDescription());
       product.setImageUrl(dto.getImageUrl());
       product.setPrice(dto.getPrice());

       Product updateProduct = productRepository.save(product);

       return ProductMapper.mapToProductResponseDto(updateProduct);

    }

    @Override
    public void deleteProduct(Long productId) {
       Product product =  productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        productRepository.delete(product);
    }
}
