package com.example.txnsystem.controller;

import com.example.txnsystem.dto.TransferRequest;
import com.example.txnsystem.model.Account;
import com.example.txnsystem.repository.AccountRepository;
import com.example.txnsystem.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TransactionController {
    private final AccountRepository accountRepository;
    private final TransactionService transactionService;

    public TransactionController(AccountRepository accountRepository, TransactionService transactionService) {
        this.accountRepository = accountRepository;
        this.transactionService = transactionService;
    }

    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(@RequestBody Account account) {
        Account saved = accountRepository.save(account);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/accounts")
    public ResponseEntity<List<Account>> getAll() {
        return ResponseEntity.ok(accountRepository.findAll());
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferRequest req) {
        transactionService.transfer(req.getFromAccountId(), req.getToAccountId(), req.getAmount());
        return ResponseEntity.ok("Transfer successful");
    }
}
