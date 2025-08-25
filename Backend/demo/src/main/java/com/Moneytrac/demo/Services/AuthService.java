package com.Moneytrac.demo.Services;

import com.Moneytrac.demo.Models.UsersModel;
import com.Moneytrac.demo.Repositories.AuthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private AuthRepo authrepo;

    public UsersModel getUsers(String username) {
        return authrepo.findByUsername(username).orElse(null);
    }
    public ResponseEntity<?> verifyUser(UsersModel user) {
        return authrepo.findByUsername(user.getUsername())
                .filter(u -> u.getPassword().equals(user.getPassword()))
                .map(u -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("exists", true);
                    response.put("role", u.getRole());
                    return new ResponseEntity<>(response, HttpStatus.OK);
                })
                .orElseGet(() -> {

                    Map<String, Object> response = new HashMap<>();
                    response.put("exists", false);
                    response.put("role", null);
                    return new ResponseEntity<>(response, HttpStatus.OK);
                });
    }



    public void addusers(UsersModel user) {
        authrepo.save(user);
    }
}
