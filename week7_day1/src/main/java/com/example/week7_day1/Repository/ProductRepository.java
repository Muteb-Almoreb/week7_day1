package com.example.week7_day1.Repository;

import com.example.week7_day1.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product , Integer> {


    Product findTopByOrderBySoldCountDesc();


    List<Product> findByPriceLessThan(double price);

}
