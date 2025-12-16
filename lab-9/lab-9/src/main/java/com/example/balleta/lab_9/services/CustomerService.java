package com.example.balleta.lab_9.services;


import com.example.balleta.lab_9.dtos.NewCustomerDto;
import com.example.balleta.lab_9.entities.Customer;
import com.example.balleta.lab_9.repositories.CustomerJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerJpaRepository customerRepo;

    public Customer createCustomer(NewCustomerDto newCustomerDto) {
        Customer customer = new Customer();
        customer.setName(newCustomerDto.name());
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        customerRepo.deleteById(id);
    }
}