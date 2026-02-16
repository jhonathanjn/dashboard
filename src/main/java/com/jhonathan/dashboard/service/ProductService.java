package com.jhonathan.dashboard.service;

import com.jhonathan.dashboard.domain.Product;
import com.jhonathan.dashboard.domain.Role;
import com.jhonathan.dashboard.dto.ProductDto;
import com.jhonathan.dashboard.exceptions.ResouceNotFoundException;
import com.jhonathan.dashboard.repository.ProductRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

    public List<Product> getAll(){
        return repository.findAll();
    }
    
    public Product getById(Long id){
        Optional<Product> getProduct = repository.findById(id);

        // Tratamento de erro, caso o id nao existir no banco
        if (!repository.existsById(id)){
            throw new ResouceNotFoundException("Product not found");
        } else {
            return getProduct.get();
        }

    }

    public Product createProduct(ProductDto dto){
        Product product = new Product();

        BeanUtils.copyProperties(dto, product);

        product.setStatus(Role.ACTIVE);

        product.setCreatedDate(LocalDateTime.now());
        product.setUpdateDate(LocalDateTime.now());

        return repository.save(product);
    }

    public  Product updateUser(ProductDto dto, Long id){
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        BeanUtils.copyProperties(dto, product);

        product.setStatus(Role.ACTIVE);

        product.setUpdateDate(LocalDateTime.now());

        return repository.save(product);
    }

    public Product deleteById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found!"));
        repository.delete(product);

        return product;
    }
}
