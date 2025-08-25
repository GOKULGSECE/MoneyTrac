package com.Moneytrac.demo.Repositories;

import com.Moneytrac.demo.Models.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<ProductItem,Integer> {
    @Query("SELECT MAX(p.item_no) FROM ProductItem p")
    Integer findLastProductId();
}
