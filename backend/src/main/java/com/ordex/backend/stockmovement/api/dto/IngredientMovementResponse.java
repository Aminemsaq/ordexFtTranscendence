package com.ordex.backend.stockmovement.api.dto;

import com.ordex.backend.common.enums.MovementType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IngredientMovementResponse {

    private Long id;

    private Long ingredientId;

    private String ingredientName;

    private MovementType movementType;

    private Double quantityChange;

    private Double price;

    private String reason;

    private Long orderId;

    private LocalDateTime createdAt;
}
