package com.ordex.backend.category.service;

import com.ordex.backend.common.entity.IngredientCategory;
import com.ordex.backend.common.exception.ResourceNotFoundException;
import com.ordex.backend.common.repository.IngredientCategoryRepository;
import com.ordex.backend.category.api.dto.CategoryResponse;
import com.ordex.backend.category.api.dto.CreateCategoryRequest;
import com.ordex.backend.category.api.dto.UpdateCategoryRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final IngredientCategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> getCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategory(Long id) {
        IngredientCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found: " + id
                        )
                );

        return toResponse(category);
    }

    @Override
    public CategoryResponse createCategory(CreateCategoryRequest request) {

        IngredientCategory category = IngredientCategory.builder()
                .title(request.getTitle())
                .build();

        IngredientCategory saved = categoryRepository.save(category);

        return toResponse(saved);
    }

    @Override
    public CategoryResponse updateCategory(
            Long id,
            UpdateCategoryRequest request) {

        IngredientCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found: " + id
                        )
                );

        category.setTitle(request.getTitle());

        IngredientCategory saved = categoryRepository.save(category);

        return toResponse(saved);
    }

    @Override
    public void deleteCategory(Long id) {

        IngredientCategory category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found: " + id
                        )
                );

        categoryRepository.delete(category);
    }

    private CategoryResponse toResponse(IngredientCategory category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .title(category.getTitle())
                .build();
    }
}
