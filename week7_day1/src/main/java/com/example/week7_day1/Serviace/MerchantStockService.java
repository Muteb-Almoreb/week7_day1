package com.example.week7_day1.Serviace;


import com.example.week7_day1.Model.MerchantStock;
import com.example.week7_day1.Repository.MerchantStockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {


    private final MerchantStockRepository merchantStockRepository;


    public MerchantStock getMerchantStockByProductAndMerchant(Integer productId, Integer merchantId) {
        return merchantStockRepository.findByProductIdAndMerchantId(productId, merchantId)
                .orElse(null);
    }


    public List<MerchantStock> getAllMerchantStock() {
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStock merchantStock) {
        merchantStockRepository.save(merchantStock);
    }

    public boolean updateMerchantStock(Integer id, MerchantStock merchantStock) {
        MerchantStock oldStock = merchantStockRepository.getById(id);
        if (oldStock == null) return false;

        oldStock.setProductId(merchantStock.getProductId());
        oldStock.setMerchantId(merchantStock.getMerchantId());
        oldStock.setStock(merchantStock.getStock());

        merchantStockRepository.save(oldStock);
        return true;
    }

    public boolean deleteMerchantStock(Integer id) {
        MerchantStock merchantStock = merchantStockRepository.getById(id);
        if (merchantStock == null) return false;

        merchantStockRepository.delete(merchantStock);
        return true;
    }
}


