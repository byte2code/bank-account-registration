package com.codingNinjas.Bank.Account.Registration;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
  This class is an implementation of a User Interface based on the selection 
  done in the console for user information.You need to complete this class 
  based on the following tasks.

   a. Adding common attributes: 
       1. String name
       2. List<Account> accountList.
   b. Override the methods of User Interface.
   c. Build the logic for all the methods based on the description mentioned in the Account Interface.

**/

@Component("user")
@Scope("singleton")
public class myUser implements User{
	
	private String name;
    private final List<Account> accountList;

    @PostConstruct
    public void init() {
        System.out.println("User bean has been instantiated and I'm the init() method");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("User bean has been closed and I'm the destroy() method");
    }
    
    // Constructor to initialize the accountList
    public myUser() {
        accountList = new ArrayList<>(); // Initialize the list to avoid NullPointerException
    }
    
    
    @Override
    public void setUserDetails(String name) {
        this.name = name;
    }

    @Override
    public void addAccount(Account account) {
        accountList.add(account);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountList;
    }

    @Override
    public String getName() {
        return name;
    }
}
