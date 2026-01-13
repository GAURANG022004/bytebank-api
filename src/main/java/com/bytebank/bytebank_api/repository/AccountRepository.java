package com.bytebank.bytebank_api.repository;

import com.bytebank.bytebank_api.model.Account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;


@Component
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
   
}
