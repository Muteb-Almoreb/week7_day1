package com.example.week7_day1.Serviace;


import com.example.week7_day1.Model.Merchant;
import com.example.week7_day1.Model.MerchantStock;
import com.example.week7_day1.Model.Product;
import com.example.week7_day1.Repository.MerchantRepository;
import com.example.week7_day1.Repository.MerchantStockRepository;
import com.example.week7_day1.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {


    private final MerchantRepository merchantRepository;

    private final MerchantStockRepository merchantStockRepository;

    private final ProductRepository productRepository;

    public List<Merchant> getAllMerchants() {
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant) {
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer id, Merchant merchant) {
        Merchant oldMerchant = merchantRepository.getById(id);
        if (oldMerchant == null)
            return false;

        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer id) {
        Merchant merchant = merchantRepository.getById(id);
        if (merchant == null)
            return false;

        merchantRepository.delete(merchant);
        return true;
    }



    public String applyDiscount(Integer merchantId, Integer productId, double discountPercent) {
        if (discountPercent <= 0 || discountPercent >= 100) {
            return "Invalid discount percentage. It must be between 0 and 100.";
        }


        if (!merchantRepository.existsById(merchantId)) {
            return "Merchant not found.";
        }


        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found.";
        }


        MerchantStock stock = merchantStockRepository
                .findByProductIdAndMerchantId(productId, merchantId)
                .orElse(null);

        if (stock == null) {
            return "Product not found in this merchant's stock.";
        }


        double oldPrice = product.getPrice();
        double discountedPrice = oldPrice - (oldPrice * discountPercent / 100);
        product.setPrice(discountedPrice);

        productRepository.save(product);

        return "Discount applied successfully. New price: " + discountedPrice;
    }

}
