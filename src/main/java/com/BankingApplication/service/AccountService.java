package com.BankingApplication.service;


import java.util.List;

import com.BankingApplication.dto.AccountDto;

public interface AccountService { 
	
	abstract AccountDto createAccount(AccountDto accountDto);
	
	abstract AccountDto getAccountById(Long id);
	
	abstract AccountDto deposit(Long id, double amount);
	
	abstract AccountDto withdrow(Long id, double amount);
	
	abstract List<AccountDto> getAllAccount();
	
	abstract void DeleteAccount(Long id);

	


	
 
	

	
	

}
