package com.example.week7_day1.Repository;

import com.example.week7_day1.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository <Category , Integer> {

}
