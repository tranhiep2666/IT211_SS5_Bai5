package com.example.it211_ss5_bai5.repository;

import com.example.it211_ss5_bai5.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
