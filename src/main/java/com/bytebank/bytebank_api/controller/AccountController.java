package com.bytebank.bytebank_api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bytebank.bytebank_api.dto.AccountDTO;
import com.bytebank.bytebank_api.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Add Account Rest API
    @PostMapping
    public ResponseEntity<AccountDTO> createAccount(@RequestBody AccountDTO accountDTO) {
        AccountDTO createdAccount = accountService.createAccount(accountDTO);
        return ResponseEntity.ok(createdAccount);
    }

    // Get Account Rest API
    @GetMapping("/{id}")
    public ResponseEntity<AccountDTO> getAccount(@PathVariable Long id) {
        AccountDTO account = accountService.getAccountHolderNameById(id);
        return ResponseEntity.ok(account);
    }

    // Deposit Amount Rest API
    @PostMapping("/{id}/deposit")
    public ResponseEntity<AccountDTO> depositAmount(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        AccountDTO account = accountService.depositAmount(id, request.get("amount"));
        return ResponseEntity.ok(account);
    }

    // Withdraw Amount Rest API
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<AccountDTO> withdrawAmount(@PathVariable Long id, @RequestBody Map<String, Double> request) {
        AccountDTO account = accountService.withdrawAmount(id, request.get("amount"));
        return ResponseEntity.ok(account);
    }

    // Get All Accounts Rest API
    @GetMapping("/all")
    public ResponseEntity<List<AccountDTO>> getAllAccounts() {
        List<AccountDTO> accounts = accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    // Update Account Rest API
    @PutMapping("/{id}/update")
    public ResponseEntity<AccountDTO> updateAccount(@PathVariable Long id, @RequestBody AccountDTO accountDTO) {
        AccountDTO account = accountService.updateAccount(id, accountDTO);
        return ResponseEntity.ok(account);
    }

    // Delete Account Rest API
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }

    // Transfer Amount Rest API
    @PostMapping("/{fromAccountId}/transfer/{toAccountId}")
    public ResponseEntity<AccountDTO> transferAmount(@PathVariable Long fromAccountId, @PathVariable Long toAccountId, @RequestBody Map<String, Double> request) {
        AccountDTO account = accountService.transferAmount(fromAccountId, toAccountId, request.get("amount"));
        return ResponseEntity.ok(account);
    }
}