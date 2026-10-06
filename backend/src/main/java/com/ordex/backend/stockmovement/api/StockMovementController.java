package com.ordex.backend.stockmovement.api;

import com.ordex.backend.stockmovement.api.dto.IngredientMovementResponse;
import com.ordex.backend.stockmovement.service.IngredientMovementService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock/movements")
@RequiredArgsConstructor
public class StockMovementController {

    private final IngredientMovementService ingredientMovementService;

    @GetMapping
    public ResponseEntity<List<IngredientMovementResponse>> getMovements() {

        return ResponseEntity.ok(
                ingredientMovementService.getMovements()
        );
    }

    @GetMapping("/ingredient/{ingredientId}")
    public ResponseEntity<List<IngredientMovementResponse>>
    getMovementsByIngredient(
            @PathVariable Long ingredientId
    ) {

        return ResponseEntity.ok(
                ingredientMovementService
                        .getMovementsByIngredient(ingredientId)
        );
    }
}
