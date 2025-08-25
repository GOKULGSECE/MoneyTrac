package com.Moneytrac.demo.Services;
import java.util.*;
import com.Moneytrac.demo.Models.PurchaseItem;
import com.Moneytrac.demo.Repositories.PurchaseRepo;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Component
public class PurchaseService {
//    List<PurchaseItem> arr = new ArrayList<>(Arrays.asList(new PurchaseItem(1,"Natural Sugar","1KG",5,350,123456787)));
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    PurchaseRepo purchaserepo;

    public List<PurchaseItem> getPurchaseDetails()
    {
        return purchaserepo.findAll();
    }
    public void setPurchaseDetails(@RequestBody PurchaseItem p)
    {
        System.out.println(p);
        purchaserepo.save(p);
    }
//    public void deletePurchaseDetails(long referenceId) {
//        purchaserepo.deleteByPaymentDetailsReferenceid(referenceId);
//    }


}
