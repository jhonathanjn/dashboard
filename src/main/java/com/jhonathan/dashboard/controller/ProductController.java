package com.jhonathan.dashboard.controller;

import com.jhonathan.dashboard.domain.Product;
import com.jhonathan.dashboard.dto.ProductDto;
import com.jhonathan.dashboard.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity getId(@PathVariable(value = "id") Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(service.getById(id));
    }

    @PostMapping("/create")
    public ResponseEntity newProduct(@RequestBody ProductDto dto){
        Product product = service.createProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity updateUser(@RequestBody ProductDto dto, @PathVariable(value = "id") Long id){
        Product upproduct = service.updateUser(dto, id);
        return ResponseEntity.status(HttpStatus.OK).body(upproduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteById(@PathVariable(value = "id") Long id){
        return ResponseEntity.status(HttpStatus.OK).body(service.deleteById(id));
    }
}
