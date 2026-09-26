package com.ordex.backend.supplier.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateSupplierRequest {

    @NotBlank(message = "Name is required")
    private String name;
}
