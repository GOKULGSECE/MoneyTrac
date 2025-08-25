package com.Moneytrac.demo.Services;

import com.Moneytrac.demo.Models.MerchantDetails;
import com.Moneytrac.demo.Models.PaymentDetails;
import com.Moneytrac.demo.Models.PurchaseItem;
import com.Moneytrac.demo.Repositories.MerchantRepo;
import com.Moneytrac.demo.Repositories.PaymentRepo;
import com.Moneytrac.demo.Repositories.PurchaseRepo;
import com.razorpay.RazorpayException;
import jakarta.transaction.Transactional;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private MerchantRepo merchantRepo;
    @Autowired
    private PurchaseRepo purchaseRepo;

    @Autowired
    private RazorPayService razorPayService;


    public List<PaymentDetails> getPaymentDetails() {
        return paymentRepo.findAll();
    }
    @Transactional
    public String processPaymentAndPurchase(String shopName, PurchaseItem purchaseItemRequest) throws RazorpayException {
        MerchantDetails merchant = merchantRepo.findAll().stream()
                .filter(m -> m.getShopName().equalsIgnoreCase(shopName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Merchant not found: " + shopName));
        String orderResponse = razorPayService.getPayments(purchaseItemRequest.getPaymentDetails().getAmount());
        JSONObject orderJson = new JSONObject(orderResponse);
        String referenceId = orderJson.getString("id");


        PaymentDetails payment = purchaseItemRequest.getPaymentDetails();
        payment.setReferenceId(referenceId);
        payment.setMerchantDetails(merchant);
        PaymentDetails savedPayment = paymentRepo.save(payment);


        purchaseItemRequest.setPaymentDetails(savedPayment);
        purchaseItemRequest.setMerchantDetails(merchant);
        purchaseRepo.save(purchaseItemRequest);

        return referenceId;
    }
}
