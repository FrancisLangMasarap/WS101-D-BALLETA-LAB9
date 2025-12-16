package com.example.balleta.lab_9.services;

import com.example.balleta.lab_9.entities.Customer;
import com.example.balleta.lab_9.entities.Invoice;
import com.example.balleta.lab_9.entities.Product;
import com.example.balleta.lab_9.repositories.CustomerJpaRepository;
import com.example.balleta.lab_9.repositories.InvoiceJpaRepository;
import com.example.balleta.lab_9.repositories.ProductJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class InvoiceService {

    private final InvoiceJpaRepository invoiceRepo;
    private final CustomerJpaRepository customerRepo;
    private final ProductJpaRepository productRepo;

    public Invoice createInvoice(Long customerId, List<Long> productIds) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<Product> products = productRepo.findAllById(productIds);
        if (products.isEmpty()) {
            throw new RuntimeException("No valid products found");
        }

        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setProducts(products);

        return invoiceRepo.save(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepo.findAll();
    }

    public Invoice getInvoiceById(Long id) {
        return invoiceRepo.findById(id).orElse(null);
    }

    public void deleteInvoice(Long id) {
        invoiceRepo.deleteById(id);
    }
}
