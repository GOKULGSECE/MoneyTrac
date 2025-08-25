package com.Moneytrac.demo.Repositories;

import com.Moneytrac.demo.Models.UsersModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthRepo extends JpaRepository<UsersModel,String> {
    Optional<UsersModel> findByUsername(String str);
}
