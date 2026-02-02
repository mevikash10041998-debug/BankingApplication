package com.BankingApplication.mapper;

import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.entity.Account;

public class AccountMapper {
	
	public static Account mapToAccountDto (AccountDto accountDto) {
		
		Account account = new Account(  
				accountDto.getId(),
				accountDto.getAccountHolderName(),
				accountDto.getBalance()
				);
		
		return account;
//		AccountDto dto = new AccountDto();
//
//        dto.setId(account.getId());
//        dto.setName(account.getName());
//        dto.setBalance(account.getBalance());
//
//        return dto;	

				
	}
	
public static AccountDto mapToAccountDto (Account account) {
		
		AccountDto accountDto = new AccountDto(
				account.getId(),
				account.getAccountHolderName(),
				account.getBalance()
				);
		
		return accountDto;
		
//		public static AccountDto mapToAccountDto (Account account) {
//		
//		        AccountDto accountDto = new AccountDto(); 
//				accountDto.setAccountHolderName(account.getAccountHolderName());
//				accountDto.setBalance(account.getBalance());
//						
//		        return accountDto ;       			
//	}
		

				
	}

}
