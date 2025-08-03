package com.example.week7_day1.Repository;

import com.example.week7_day1.Model.MerchantStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantStockRepository extends JpaRepository <MerchantStock , Integer> {

    Optional<MerchantStock> findByProductIdAndMerchantId(Integer productId, Integer merchantId);

}
