package com.Moneytrac.demo.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name="payment_details")
@Getter
@Setter
public class PaymentDetails {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="reference_id")
    private String referenceId;
    @Column(name="amount_paid")
    private int amount;
    @ManyToOne
    @JoinColumn(name = "shop_no", referencedColumnName = "shop_no", nullable = false)
    private MerchantDetails merchantDetails;

    @OneToMany(mappedBy = "paymentDetails", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseItem> purchaseItems;

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public MerchantDetails getMerchantDetails() {
        return merchantDetails;
    }

    public void setMerchantDetails(MerchantDetails merchantDetails) {
        this.merchantDetails = merchantDetails;
    }
}
