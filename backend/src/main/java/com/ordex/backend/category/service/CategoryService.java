package com.ordex.backend.category.service;

import com.ordex.backend.category.api.dto.CategoryResponse;
import com.ordex.backend.category.api.dto.CreateCategoryRequest;
import com.ordex.backend.category.api.dto.UpdateCategoryRequest;

import java.util.List;

public interface CategoryService {

    List<CategoryResponse> getCategories();

    CategoryResponse getCategory(Long id);

    CategoryResponse createCategory(CreateCategoryRequest request);

    CategoryResponse updateCategory(Long id, UpdateCategoryRequest request);

    void deleteCategory(Long id);
}
