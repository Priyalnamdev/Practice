package com.example.Product.Repository;

import com.example.Product.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatRepository extends JpaRepository<Category, Integer> {
}
