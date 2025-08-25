package com.Moneytrac.demo.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "purchase_item")
@Getter
@Setter
public class PurchaseItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="item_no")
    private int itemNo;

    @Column(name="item_name", nullable=false)
    private String itemName;

    @Column(name="weight")
    private String weight;

    @Column(name="quantity", nullable=false)
    private int quantity;

    @Column(name="rate", nullable=false)
    private int rate;

    @ManyToOne
    @JoinColumn(name = "reference_id", referencedColumnName = "reference_id", nullable = false)
    private PaymentDetails paymentDetails;

    public MerchantDetails getMerchantDetails() {
        return merchantDetails;
    }

    public void setMerchantDetails(MerchantDetails merchantDetails) {
        this.merchantDetails = merchantDetails;
    }

    public PaymentDetails getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(PaymentDetails paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    @ManyToOne
    @JoinColumn(name = "shop_no", referencedColumnName = "shop_no", nullable = false)
    private MerchantDetails merchantDetails;
}
