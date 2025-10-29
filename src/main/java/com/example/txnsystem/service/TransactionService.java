package com.example.txnsystem.service;

import com.example.txnsystem.exception.InsufficientFundsException;
import com.example.txnsystem.model.Account;
import com.example.txnsystem.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final AiService aiService;

    public TransactionService(AccountRepository accountRepository, AiService aiService) {
        this.accountRepository = accountRepository;
        this.aiService = aiService;
    }

    @Transactional(rollbackFor = Exception.class)
    public void transfer(Long fromId, Long toId, double amount) {
        // Basic AI check (heuristic)
        double risk = aiService.fraudRiskScore(fromId, toId, amount);
        if (risk > 0.9) {
            throw new RuntimeException("Transaction flagged as high risk by AI service (score=" + risk + ")");
        }

        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new IllegalArgumentException("From account not found: " + fromId));
        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new IllegalArgumentException("To account not found: " + toId));

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + fromId);
        }

        // debit and credit
        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);

        // simulate something that could fail (uncomment to test rollback)
        // if (amount > 5000) throw new RuntimeException("Simulated failure after debit to test rollback.");

        to.setBalance(to.getBalance() + amount);
        accountRepository.save(to);
    }
}
