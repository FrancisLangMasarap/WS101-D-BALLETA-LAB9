package com.example.balleta.lab_9.repositories;

import com.example.balleta.lab_9.entities.Invoice;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceJpaRepository extends JpaRepository<@NonNull Invoice, @NonNull Long> {
    @NonNull
    @Override
    List<@NonNull Invoice> findAll();
}