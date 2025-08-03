package com.example.week7_day1.Serviace;


import com.example.week7_day1.Model.Merchant;
import com.example.week7_day1.Model.MerchantStock;
import com.example.week7_day1.Model.Product;
import com.example.week7_day1.Model.User;
import com.example.week7_day1.Repository.MerchantRepository;
import com.example.week7_day1.Repository.MerchantStockRepository;
import com.example.week7_day1.Repository.ProductRepository;
import com.example.week7_day1.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final ProductRepository productRepository;

    private final MerchantRepository merchantRepository;

    private final MerchantStockRepository merchantStockRepository;

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);

    }

    public Boolean updateUser(Integer id, User user) {
        User oldUser = userRepository.getById(id);
        if (oldUser == null) {
            return false;
        }

        oldUser.setBalance(user.getBalance());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setRole(user.getRole());
        oldUser.setReturned(user.isReturned());
        oldUser.setHasPurchased(user.getHasPurchased());
        oldUser.setUsername(user.getUsername());
        oldUser.setLastPurchasedProductId(user.getLastPurchasedProductId());
        oldUser.setPurchaseCount(user.getPurchaseCount());
        oldUser.setHasReceivedGift(user.isHasReceivedGift());


        userRepository.save(oldUser);
        return true;

    }

    public Boolean deleteUser(Integer id) {
        User user = userRepository.getById(id);

        if (user == null) {
            return false;
        }

        userRepository.delete(user);
        return true;

    }


    public String buyProduct(Integer productId, Integer merchantId, Integer userId) {


        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return "User not found";

        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "Product not found";

        }

        Merchant merchant = merchantRepository.findById(merchantId).orElse(null);
        if (merchant == null) {
            return "Merchant not found";

        }

        MerchantStock stock = merchantStockRepository
                .findByProductIdAndMerchantId(productId, merchantId)
                .orElse(null);


        if (stock.getStock() <= 0)
            return "Product out of stock";


        boolean isFirstPurchase = user.getHasPurchased() == null || !user.getHasPurchased();
        double price = product.getPrice();
        if (isFirstPurchase) price = price / 2;

        if (user.getBalance() < price) return "User does not have enough balance";


        user.setBalance(user.getBalance() - price);
        stock.setStock(stock.getStock() - 1);
        user.setLastPurchasedProductId(productId.toString());
        user.setReturned(false);
        user.setPurchaseCount(user.getPurchaseCount() + 1);
        product.setSoldCount(product.getSoldCount() + 1);

        String message = "Purchase successful. Final price: " + price;

        if (isFirstPurchase) {
            user.setHasPurchased(true);
        }


        if (user.getPurchaseCount() >= 10 && !user.isHasReceivedGift()) {
            user.setBalance(user.getBalance() + 500);
            user.setHasReceivedGift(true);
            message += " + Gift 500 added to balance!";
        }


        userRepository.save(user);
        merchantStockRepository.save(stock);
        productRepository.save(product);

        return message;


    }



    public String returnProduct(Integer productId, Integer userId) {
        User user = userRepository.getById(userId);
        if (user == null) return "User not found";

        if (user.getLastPurchasedProductId() == null ||
                !user.getLastPurchasedProductId().equals(String.valueOf(productId))) {
            return "User did not purchase this product";
        }

        if (user.isReturned()) {
            return "Product already returned";
        }

        user.setReturned(true);
        userRepository.save(user);

        return "Return successful. Delivery agent will pick up the product.";
    }

    public String checkGift(Integer userId) {
        User user = userRepository.getById(userId);
        if (user == null) return "User not found.";

        if (user.getPurchaseCount() >= 10) {
            if (user.isHasReceivedGift()) {
                return "User has received the gift.";
            } else {
                return "User is eligible for the gift but has not received it.";
            }
        } else {
            return "User has not made 10 purchases yet.";
        }
    }



    public String checkFirstTimeDiscount(Integer userId) {
        User user = userRepository.getById(userId);
        if (user == null) return "User not found.";

        if (user.getHasPurchased() == null || !user.getHasPurchased()) {
            return "User is eligible for a 50% discount on first purchase.";
        } else {
            return "User has already made a purchase. Not eligible for the discount.";
        }
    }




}
