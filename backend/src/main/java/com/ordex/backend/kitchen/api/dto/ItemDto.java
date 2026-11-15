package com.ordex.backend.kitchen.api.dto;

import java.math.BigDecimal;
import java.util.List;


public record ItemDto(
    String name,
    BigDecimal quantity,
    String note,
    List<SupplementDto> supplement
) {}