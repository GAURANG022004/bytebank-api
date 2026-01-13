package com.bytebank.bytebank_api.service;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.bytebank.bytebank_api.dto.AccountDTO;

@Component  
@Service
public interface AccountService {
    AccountDTO createAccount(AccountDTO accountDTO);

    AccountDTO getAccountHolderNameById(Long id);

    AccountDTO depositAmount(Long id, double amount);

    AccountDTO withdrawAmount(Long id, double amount);

    List<AccountDTO> getAllAccounts();

    AccountDTO updateAccount(Long id, AccountDTO accountDTO);

    void deleteAccount(Long id);

    //transfer amount between accounts
    AccountDTO transferAmount(Long fromAccountId, Long toAccountId, double amount);
}
