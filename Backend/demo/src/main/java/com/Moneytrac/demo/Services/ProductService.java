package com.Moneytrac.demo.Services;
import java.io.IOException;
import java.util.*;
import com.Moneytrac.demo.Models.ProductItem;
import com.Moneytrac.demo.Repositories.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProductService {
//    List<ProductItem> products = new ArrayList<>(Arrays.asList(new ProductItem()));
    @Autowired
    ProductRepo repo;

    public List<ProductItem> getproducts() {
        return repo.findAll();
    }

    public ProductItem addProducts(ProductItem p) throws IOException {
//        p.setImageName(multipartFile.getOriginalFilename());
//        p.setImageSize(multipartFile.getBytes());
//        p.setImageType(multipartFile.getContentType());
        repo.save(p);
        return p;
    }
    public ProductItem getProductById(int productId)
    {
        return (ProductItem) repo.findAll().stream().filter(e->e.getItem_no() == productId);
    }
    public int findLastProduct()
    {
        return repo.findLastProductId();
    }
}
