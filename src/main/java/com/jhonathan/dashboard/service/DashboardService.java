package com.jhonathan.dashboard.service;


import com.jhonathan.dashboard.domain.Role;
import com.jhonathan.dashboard.dto.DashboardProductSummaryDto;
import com.jhonathan.dashboard.dto.DashboardStockValueDto;
import com.jhonathan.dashboard.dto.DashboardRankingDto;
import com.jhonathan.dashboard.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;


@Service
public class DashboardService {

    @Autowired
    private ProductRepository repository;

    private static final int LOW_STOCK_LIMIT = 10;

    public DashboardProductSummaryDto getInfoDash(){
       Long totalProducts = repository.count();
       Long productsActives = repository.countByStatus(Role.ACTIVE);
       Long productsInactves = repository.countByStatus(Role.INACTIVE);
       Long outOfStockProducts = repository.countByQuantidade(0);
       Long lowStockProducts = repository.countByQuantidadeLessThanEqual(LOW_STOCK_LIMIT);

       return new DashboardProductSummaryDto(totalProducts, productsActives, productsInactves, outOfStockProducts, lowStockProducts);

    }

    public DashboardStockValueDto valueStock(){
        BigDecimal totalStockValue = repository.totalStockValue();
        return new DashboardStockValueDto(totalStockValue);
    }

    public List<DashboardRankingDto> getTopPriceStock(){

        Pageable topFive = PageRequest.of(0, 5);

        return repository.topFiveProducts(topFive)
                .stream()
                .map(p -> new DashboardRankingDto(
                        p.getId(),
                        p.getName(),
                        p.getQuantidade()
                ))
                .toList();
    }



}
