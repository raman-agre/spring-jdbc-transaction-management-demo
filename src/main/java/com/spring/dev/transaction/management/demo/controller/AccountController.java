package com.spring.dev.transaction.management.demo.controller;

import com.spring.dev.transaction.management.demo.model.Account;
import com.spring.dev.transaction.management.demo.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {

    AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping("/deposit/{accountNumber}")
    public ResponseEntity<String> deposit(@PathVariable int accountNumber, @RequestParam int amount){
       try{
           int balance = accountService.deposit(accountNumber, amount);
           return ResponseEntity.ok("Deposited successfully. New balance: " + balance);
       } catch (IllegalArgumentException e) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
       }


    }

    @GetMapping("/balance/{accountNumber}")
    public ResponseEntity<String> checkBalance(@PathVariable int accountNumber){
        try {
            int balance = accountService.checkBalance(accountNumber);
            return ResponseEntity.ok("Current balance is: " + balance);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
