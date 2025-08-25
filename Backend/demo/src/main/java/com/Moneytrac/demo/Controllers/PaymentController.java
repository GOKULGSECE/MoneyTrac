package com.Moneytrac.demo.Controllers;

import com.Moneytrac.demo.Models.MerchantDetails;
import com.Moneytrac.demo.Models.PaymentDetails;
import com.Moneytrac.demo.Models.PurchaseItem;
import com.Moneytrac.demo.Services.MerchantService;
import com.Moneytrac.demo.Services.PaymentService;
import com.Moneytrac.demo.Services.RazorPayService;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService service;

    @Autowired
    RazorPayService razorPayService;

    @Autowired
    MerchantService merhcant;
    @GetMapping
    public List<PaymentDetails> getPaymentsDetails() {
        return service.getPaymentDetails();
    }

    @PostMapping("/pay/{shopName}")
    public ResponseEntity<?> createPayment(
            @PathVariable String shopName,
            @RequestBody PurchaseItem purchaseItemRequest) throws RazorpayException {

        String referenceId = service.processPaymentAndPurchase(shopName, purchaseItemRequest);
        return new ResponseEntity<>(referenceId, HttpStatus.OK);
    }

}
