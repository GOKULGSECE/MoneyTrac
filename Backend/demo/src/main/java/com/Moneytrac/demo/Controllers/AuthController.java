package com.Moneytrac.demo.Controllers;

import com.Moneytrac.demo.Models.UsersModel;
import com.Moneytrac.demo.Services.AuthService;
import lombok.Data;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/login")
public class AuthController {
    @Autowired
    private AuthService auth;
    @GetMapping()
    public UsersModel getusers(@RequestBody UsersModel user )
    {
        return (auth.getUsers(user.getUsername()));
    }
    @PostMapping("/addusers")
    public String addusers(@RequestBody UsersModel user)
    {
        ResponseEntity<?> res = verifyUser(user);
        if(HttpStatus.OK == res.getStatusCode()){
            auth.addusers(user);
            return "added as not there";
        }
        return "user already exists";
    }
    @PostMapping("/check")
    public ResponseEntity<?> verifyUser(@RequestBody UsersModel user)
    {
        return auth.verifyUser(user);
    }







}
