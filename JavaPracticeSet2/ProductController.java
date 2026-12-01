
package com.example.welcomeapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(101, "Laptop", "Electronics", 55000));
        products.add(new Product(102, "Mobile", "Electronics", 20000));
        products.add(new Product(103, "Chair", "Furniture", 3000));
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody Product product) {
        products.add(product);
        return "Product added successfully";
    }

    @PutMapping("/products/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                product.setProductName(updatedProduct.getProductName());
                product.setCategory(updatedProduct.getCategory());
                product.setPrice(updatedProduct.getPrice());

                return "Product updated successfully";
            }
        }
        return "Product not found";
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                products.remove(product);
                return "Product deleted successfully";
            }
        }
        return "Product not found";
    }
}
