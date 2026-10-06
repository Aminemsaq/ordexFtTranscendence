package com.ordex.backend.stockmovement.service;

import com.ordex.backend.stockmovement.api.dto.IngredientMovementResponse;

import java.util.List;

public interface IngredientMovementService {

    List<IngredientMovementResponse> getMovements();

    List<IngredientMovementResponse> getMovementsByIngredient(
            Long ingredientId
    );
}
