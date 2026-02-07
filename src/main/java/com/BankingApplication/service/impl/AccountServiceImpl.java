package com.BankingApplication.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.entity.Account;
import com.BankingApplication.mapper.AccountMapper;
import com.BankingApplication.repository.AccountRepository;
import com.BankingApplication.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {
	
	private AccountRepository  accountRepository;
	
	public AccountServiceImpl(AccountRepository accountRepository) {
		super();
		this.accountRepository = accountRepository;
	}
	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		
		Account account = AccountMapper.mapToAccountDto(accountDto);
		//internally in mapclass using setters
 		
//		public static Account mapToAccountDto (AccountDto accountDto) {
		
//		Account account = new Account(  
//				accountDto.getId(),
//				accountDto.getAccountHolderName(),
//				accountDto.getBalance()
//				);
//		
//		return account;
//				
//	}
		
		Account savedAccount = accountRepository.save(account);
		  
		return AccountMapper.mapToAccountDto(savedAccount);
//internally in mapclass using setters
//		
//		AccountDto accountDto = new AccountDto(
//				account.getId(),
//				account.getAccountHolderName(),
//				account.getBalance()
//				);
//		
//		return accountDto;
//					}
	}
		
	@Override
	public AccountDto getAccountById(Long id) {
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
////	Yahan deep magic hota hai 
////	save() JPA ka method hai
////	Hibernate check karta hai:
////	ID null - INSERT/ by here client id
////	SQL internally generate hota hai
		return AccountMapper.mapToAccountDto(account);
		//internally
//				
//		public static AccountDto mapToAccountDto (Account account) {
//		
//		        AccountDto accountDto = new AccountDto(); 
//				accountDto.setAccountHolderName(account.getAccountHolderName());
//				accountDto.setBalance(account.getBalance());
//						
//		        return accountDto ;       			
//	}
	}
	
	@Override
	public AccountDto deposit(Long id, double amount) {
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));  //get data data by repo
        double toatalBalance = account.getBalance() + amount;       //add new amt + db amt = totalBalance
        account.setBalance(toatalBalance);                          //set totalBalance in account
        Account savedAccount = accountRepository.save(account);     //send account to repo 
        
		return AccountMapper.mapToAccountDto(savedAccount);         //savedAccount convert in dto then return to client
	}
	
	@Override
	public AccountDto withdrow(Long id, double amount) {
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));  //get data data by repo

		if(account.getBalance() < amount) {
			throw new RuntimeException("Your Account Balance Is Insufficient ");
		}
		double toatalBalance = account.getBalance() - amount;     // new amt - db amt = totalBalance
		account.setBalance(toatalBalance);                        //set totalBalance in account
		 Account savedAccount = accountRepository.save(account);  //savedAccount convert in dto then return to client
		
		
		return AccountMapper.mapToAccountDto(savedAccount);       //savedAccount convert in dto then return to client
	}
	
	@Override
	public List<AccountDto> getAllAccount() {
		return accountRepository.findAll().stream().map((account) ->AccountMapper.mapToAccountDto(account) ).collect(Collectors.toList());
		
	}
	          
	@Override
	public void DeleteAccount(Long id) {
		Account account = accountRepository.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));  //get data data by repo
		accountRepository.delete(account);      
	}
	
	
	
}
