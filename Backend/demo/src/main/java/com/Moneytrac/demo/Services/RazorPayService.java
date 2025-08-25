package com.Moneytrac.demo.Services;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorPayService {

    @Value("${razorpay.api.key}")
    private String key;

    @Value("${razorpay.api.secret}")
    private String secret;

    public String getPayments(int amount) throws RazorpayException {
        RazorpayClient razorpayClient = new RazorpayClient(key, secret);

        JSONObject json = new JSONObject();
        json.put("amount", amount * 100);
        json.put("currency", "INR");
        json.put("receipt", "txn_" + System.currentTimeMillis());

        Order order = razorpayClient.orders.create(json);
        return order.toString();
    }
}
