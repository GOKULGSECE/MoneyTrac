package com.Moneytrac.demo.Controllers;

import com.Moneytrac.demo.Models.MerchantDetails;
import com.Moneytrac.demo.Repositories.MerchantRepo;
import com.Moneytrac.demo.Services.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@Component
@RestController
@RequestMapping("/merchant")
public class MerchantController  {
    @Autowired
    MerchantService merchant;
    @PostMapping("/add")
    public String SetMerchantDetails(@RequestBody MerchantDetails m)
    {
        try{
            merchant.setMerchantDetails(m);
            return "Success";
        }catch(Exception e)
        {
            return e.toString();
        }
    }


}
