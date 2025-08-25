package com.Moneytrac.demo.Services;

import com.Moneytrac.demo.Models.MerchantDetails;
import com.Moneytrac.demo.Repositories.MerchantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MerchantService {
    @Autowired
    MerchantRepo Repo;
    public void setMerchantDetails(MerchantDetails data)
    {
        Repo.save(data);
    }
    public MerchantDetails getByShopName(String shopName) {
        return Repo.findAll()
                .stream()
                .filter(m -> m.getShopName().equals(shopName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Merchant not found: " + shopName));
    }


}
