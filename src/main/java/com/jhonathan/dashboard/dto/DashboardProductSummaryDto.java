package com.jhonathan.dashboard.dto;

public record DashboardProductSummaryDto
        (
                Long totalProducts,
                Long productsActives,
                Long productsInactves,
                Long outOfStockProducts,
                Long lowStockProducts
        ) {
}
