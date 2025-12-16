package com.example.balleta.lab_9.services;

import com.example.balleta.lab_9.dtos.NewProductDto;
import com.example.balleta.lab_9.entities.Product;
import com.example.balleta.lab_9.repositories.ProductJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductJpaRepository productJpaRepository;

    public List<Product> getProducts() {
        return this.productJpaRepository.findAll();
    }

    public Product getProductById(long id) {
        return this.productJpaRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Resource not found"));
    }

    public Product addProduct(NewProductDto newProductDto) {
        Product product = new Product();
        product.setName(newProductDto.name());
        product.setPrice(newProductDto.price());
        return this.productJpaRepository.save(product);
    }

    public void deleteProductById(long id) {
        this.productJpaRepository.deleteById(id);
    }

    public void updateProductById(long id, NewProductDto newProductDto) {
        Product product = this.getProductById(id);
        product.setName(newProductDto.name());
        product.setPrice(newProductDto.price());
        this.productJpaRepository.save(product);
    }
}
