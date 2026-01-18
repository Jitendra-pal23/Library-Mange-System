package com.example.exam_folder_by_jitendra_kumar_pal.repository;

import com.example.exam_folder_by_jitendra_kumar_pal.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
