package com.example.balleta.lab_9.repositories;

import com.example.balleta.lab_9.entities.Product;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductJpaRepository extends JpaRepository<@NonNull Product, @NonNull Long> {
    @Override
    @NonNull
    List<Product> findAll();
}
