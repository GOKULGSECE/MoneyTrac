package com.Moneytrac.demo.Repositories;

import com.Moneytrac.demo.Models.MerchantDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MerchantRepo extends JpaRepository<MerchantDetails, Integer> {
    Optional<MerchantDetails> findByShopName(String shop_name);

    public MerchantDetails findByShopNo(int shopNo);
}
