package com.jhonathan.dashboard.repository;


import com.jhonathan.dashboard.domain.Product;
import com.jhonathan.dashboard.domain.Role;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>{

    Long countByStatus(Role status);
    Long countByQuantidade(int quantidade);
    Long countByQuantidadeLessThanEqual(int quantidade);

    @Query("""
        SELECT COALESCE(SUM(p.price * p.quantidade), 0)
        FROM Product p
            
    """)
    BigDecimal totalStockValue();

    @Query("""
            SELECT p
            FROM Product p
            ORDER BY p.quantidade DESC
    """)
    List<Product> topFiveProducts(Pageable pageable);

}
