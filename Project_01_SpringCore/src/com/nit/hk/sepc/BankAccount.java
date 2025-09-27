package com.nit.hk.sepc;

import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;

public interface BankAccount {
	public void deposit(double amt) 
			throws InvaliAmountException;
	
	public void withdraw(double amt) 
			throws InvaliAmountException,InSufficientFundsException;
	
	public void currentBalance();
	
	public void transferAmount(BankAccount destAcc,double amt)
			throws InvaliAmountException,InSufficientFundsException;
}
