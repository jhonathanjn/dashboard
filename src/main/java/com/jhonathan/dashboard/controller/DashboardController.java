package com.jhonathan.dashboard.controller;

import com.jhonathan.dashboard.dto.DashboardProductSummaryDto;
import com.jhonathan.dashboard.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping
    public ResponseEntity<DashboardProductSummaryDto> getDashboard(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getInfoDash());
    }

    @GetMapping("/v")
    public ResponseEntity getTotalStockValue(){
        return ResponseEntity.status(HttpStatus.OK).body(service.valueStock());
    }

    @GetMapping("/t")
    public ResponseEntity topProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getTopPriceStock());
    }
}
