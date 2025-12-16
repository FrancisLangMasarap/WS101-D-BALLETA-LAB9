package com.example.balleta.lab_9.repositories;

import com.example.balleta.lab_9.entities.Customer;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerJpaRepository extends JpaRepository<@NonNull Customer, @NonNull Long> {
    @NonNull
    @Override
    List<@NonNull Customer> findAll();
}

