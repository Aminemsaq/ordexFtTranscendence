package com.ordex.backend.ingredients.service;

import java.util.List;

import com.ordex.backend.ingredients.api.dto.CreateIngredientRequest;
import com.ordex.backend.ingredients.api.dto.IngredientResponse;
import com.ordex.backend.ingredients.api.dto.UpdateIngredientRequest;

public interface ingredientsService {

    List<IngredientResponse> getIngredients(String search);

    List<IngredientResponse> getArchivedIngredients(String search);

    IngredientResponse getIngredient(Long id);

    IngredientResponse createIngredient(
            CreateIngredientRequest request
    );

    IngredientResponse updateIngredient(
            Long id,
            UpdateIngredientRequest request
    );

    void deleteIngredient(Long id);

    void restoreIngredient(Long id);
}
