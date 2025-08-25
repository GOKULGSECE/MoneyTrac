package com.Moneytrac.demo.Controllers;

import java.util.*;
import com.Moneytrac.demo.Models.PurchaseItem;
import com.Moneytrac.demo.Services.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    PurchaseService service;

    @GetMapping
    public List<PurchaseItem> getPurchaseDetails() {
        List<PurchaseItem> purchaseDetails = service.getPurchaseDetails();
        for (PurchaseItem p : purchaseDetails) {
            System.out.println(p.toString());
        }
        return purchaseDetails;
    }

    @PostMapping("/addpurchase")
    public String setPurchaseDetails(@RequestBody PurchaseItem p) {
        service.setPurchaseDetails(p);
        return "Purchase Details added successfully";
    }
//    @DeleteMapping("/delete/{referenceId}")
//    public String deletePurchaseDetails(@PathVariable long referenceId) {
//        service.deletePurchaseDetails(referenceId);
//        return "Deleted successfully";
//    }
}
