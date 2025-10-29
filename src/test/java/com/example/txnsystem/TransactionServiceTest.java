package com.example.txnsystem;

import com.example.txnsystem.model.Account;
import com.example.txnsystem.repository.AccountRepository;
import com.example.txnsystem.service.AiService;
import com.example.txnsystem.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TransactionServiceTest {

    @Autowired
    private AccountRepository accountRepository;

    @Test
    public void contextLoads() {
        // Basic smoke test to ensure repository is up
        Account a = new Account(null, "Test", 1000.0);
        accountRepository.save(a);
        assertNotNull(a.getId());
    }
}
