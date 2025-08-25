package com.Moneytrac.demo.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="merchant_details")
@Getter
@Setter
public class MerchantDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="shop_no")
    private int shopNo;

    @Column(name="shop_name", nullable=false)
    private String shopName;

    @Column(name="category")
    private String category;

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public int getShopNo() {
        return shopNo;
    }

    public void setShopNo(int shopNo) {
        this.shopNo = shopNo;
    }

    @Column(name="owner_name")
    private String ownerName;

    @Column(name="mobile_no")
    private String mobileNo;

//    public void setShopName(String shopName) {
//        this.shopName = shopName;
//    }
//    public String getshopName()
//    {
//        return shopName;
//    }
}
