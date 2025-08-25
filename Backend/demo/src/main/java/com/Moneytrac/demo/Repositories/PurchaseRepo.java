package com.Moneytrac.demo.Repositories;

import com.Moneytrac.demo.Models.PurchaseItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRepo extends JpaRepository<PurchaseItem, Integer> {
//    void deleteByPaymentDetailsReferenceid(long referenceId);
}

