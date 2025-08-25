package com.Moneytrac.demo.Controllers;

import com.Moneytrac.demo.Models.ProductItem;
import com.Moneytrac.demo.Services.ProductService;
import okhttp3.Response;
import org.json.HTTP;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Component
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService service;
    @GetMapping
    public List<ProductItem> getproducts()
    {
        List<ProductItem> list1 = service.getproducts();
        return list1;
    }
    @PostMapping("/addproducts")
    public ResponseEntity<?> addProducts(@RequestBody ProductItem p) {
        try {
            ProductItem productItem = service.addProducts(p);
            return new ResponseEntity<>(productItem, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }


//    @GetMapping("/image/{productId}")
//    public ResponseEntity<?> getImageById(@PathVariable int productId)
//    {
//        ProductItem product = service.getProductById(productId);
//        byte[] image = product.getImageSize();
//        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(image);
//    }
    @GetMapping("/last")
    public int getLastProduct()
    {
        return service.findLastProduct();
    }
}
