package com.example.balleta.lab_9.controllers;

import com.example.balleta.lab_9.dtos.NewProductDto;
import com.example.balleta.lab_9.entities.Product;
import com.example.balleta.lab_9.services.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Product> getProducts() { return this.productService.getProducts(); }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Product getProductById(@PathVariable long id) { return this.productService.getProductById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(@RequestBody NewProductDto newProductDto) { return this.productService.addProduct(newProductDto); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteProductById(@PathVariable long id) { this.productService.deleteProductById(id); }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateProductById(@PathVariable long id, @RequestBody NewProductDto newProductDto) { this.productService.updateProductById(id, newProductDto); }

}
