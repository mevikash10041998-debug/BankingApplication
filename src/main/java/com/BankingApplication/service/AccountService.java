package com.BankingApplication.service;


import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.entity.Account;

public interface AccountService { 
	
	abstract AccountDto createAccount(AccountDto accountDto);
	
	abstract AccountDto getAccountById(Long id);
	
	abstract AccountDto deposit(Long id, double amount);
 
	

	
	

}
