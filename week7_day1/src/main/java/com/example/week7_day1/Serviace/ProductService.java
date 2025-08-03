package com.example.week7_day1.Serviace;

import com.example.week7_day1.Model.Product;
import com.example.week7_day1.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void addProduct(Product product) {
        productRepository.save(product);
    }

    public boolean updateProduct(Integer id, Product product) {
        Product oldProduct = productRepository.getById(id);
        if (oldProduct == null) return false;

        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryId(product.getCategoryId());
        oldProduct.setSoldCount(product.getSoldCount());

        productRepository.save(oldProduct);
        return true;
    }

    public boolean deleteProduct(Integer id) {
        Product product = productRepository.getById(id);
        if (product == null) return false;

        productRepository.delete(product);
        return true;
    }


    public Product getTopSellingProduct() {
        return productRepository.findTopByOrderBySoldCountDesc();
    }

    public List<Product> getProductsBelowPrice(double price) {
        return productRepository.findByPriceLessThan(price);
    }
}
