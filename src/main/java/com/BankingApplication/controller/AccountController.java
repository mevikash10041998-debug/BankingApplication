package com.BankingApplication.controller;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BankingApplication.dto.AccountDto;
import com.BankingApplication.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	
	private AccountService accountService;
	
	public AccountController(AccountService accountService) {
		super();
		this.accountService = accountService;
	}

//add account rest-api
@PostMapping
public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){  
		System.out.println(accountDto);
		return new ResponseEntity<>(accountService.createAccount(accountDto),HttpStatus.CREATED);
	}

@GetMapping("/{id}")
public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
	AccountDto accountDto = accountService.getAccountById(id);
	return ResponseEntity.ok(accountDto);
	
}

@PutMapping("/{id}/deposit")
public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody  Map<String, Double> request){
	
	Double amount = request.get("amount");
	AccountDto accountDto = accountService.deposit(id, amount);
	 
	return ResponseEntity.ok(accountDto);
	    
} 
@PutMapping("/{id}/withdrow")
public ResponseEntity<AccountDto> withdrow(@PathVariable Long id, @RequestBody  Map<String, Double> request){
	
	Double amount = request.get("amount");
	AccountDto accountDto = accountService.withdrow(id, amount);
	 
	return ResponseEntity.ok(accountDto);
	
}

@GetMapping
public ResponseEntity<List<AccountDto>> getAllAccount(){
	 List<AccountDto> accountDto = accountService.getAllAccount();
	 return ResponseEntity.ok(accountDto);
	
}

@DeleteMapping("/{id}")
public ResponseEntity<String> DeleteAccount(@PathVariable Long id){
	 accountService.DeleteAccount(id);
	return ResponseEntity.ok("Account deleted successfully !!");
	
}

}


