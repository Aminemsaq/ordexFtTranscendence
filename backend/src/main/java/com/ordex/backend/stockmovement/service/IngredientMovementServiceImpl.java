package com.ordex.backend.stockmovement.service;

import com.ordex.backend.common.entity.IngredientMovement;
import com.ordex.backend.common.repository.IngredientMovementRepository;
import com.ordex.backend.stockmovement.api.dto.IngredientMovementResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class IngredientMovementServiceImpl
        implements IngredientMovementService {

    private final IngredientMovementRepository ingredientMovementRepository;

    @Override
    public List<IngredientMovementResponse> getMovements() {

        return ingredientMovementRepository
                .findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<IngredientMovementResponse> getMovementsByIngredient(
            Long ingredientId
    ) {

        return ingredientMovementRepository
                .findByIngredientIdOrderByCreatedAtDesc(ingredientId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private IngredientMovementResponse toResponse(
            IngredientMovement movement
    ) {

        Long orderId = null;

        if (movement.getOrder() != null) {
            orderId = movement.getOrder().getId();
        }

        return IngredientMovementResponse.builder()
                .id(movement.getId())
                .ingredientId(movement.getIngredient().getId())
                .ingredientName(movement.getIngredient().getName())
                .movementType(movement.getMovementType())
                .quantityChange(movement.getQuantityChange())
                .price(movement.getPrice())
                .reason(movement.getReason())
                .orderId(orderId)
                .createdAt(movement.getCreatedAt())
                .build();
    }
}
