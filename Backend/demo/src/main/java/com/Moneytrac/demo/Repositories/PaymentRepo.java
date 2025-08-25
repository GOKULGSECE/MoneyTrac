package com.Moneytrac.demo.Repositories;

import com.Moneytrac.demo.Models.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<PaymentDetails,Integer>
{

}