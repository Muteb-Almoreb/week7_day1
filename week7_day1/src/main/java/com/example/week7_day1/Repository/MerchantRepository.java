package com.example.week7_day1.Repository;

import com.example.week7_day1.Model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends JpaRepository <Merchant,Integer> {
}
