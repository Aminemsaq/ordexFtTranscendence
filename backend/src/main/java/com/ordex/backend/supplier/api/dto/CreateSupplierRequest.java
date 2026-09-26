package com.ordex.backend.supplier.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
public class CreateSupplierRequest {

    @NotBlank(message = "Name is required")
    private String name;
}
