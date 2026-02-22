package com.cojuny.fprp.catalog.svc.dto;

import java.math.BigDecimal;

public record ProductResponse(
        String id,
        String name,
        String description,
        String category,
        BigDecimal price,
        String currency
) {}