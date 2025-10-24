package com.spring.dev.transaction.management.demo.service;

import ch.qos.logback.classic.spi.IThrowableProxy;
import com.spring.dev.transaction.management.demo.model.Account;
import com.spring.dev.transaction.management.demo.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class AccountService {

    AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public int deposit(int accountNumber, int amount){
        Account account = getAccountDetails(accountNumber);
        account.setBalance(account.getBalance() + amount);
        accountRepository.update(account);
        return account.getBalance();
    }

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
    public int checkBalance(int accountNumber){
        Account account = getAccountDetails(accountNumber);
        return account.getBalance();
    }

    public Account getAccountDetails(int accountNumber){
        return Optional.ofNullable(accountRepository.findByAccountNumber(accountNumber))
                .orElseThrow(() -> new IllegalArgumentException("Account not found:" + accountNumber));
    }


}









