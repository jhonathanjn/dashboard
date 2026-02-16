package com.jhonathan.dashboard.dto;

import jakarta.persistence.Column;

import java.math.BigDecimal;

public record ProductDto
        (
                String name,
                String description,
                BigDecimal price,
                Integer quantidade
        )
{ }
