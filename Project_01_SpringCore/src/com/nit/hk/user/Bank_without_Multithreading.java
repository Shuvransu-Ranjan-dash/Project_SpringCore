package com.nit.hk.user;

import com.nit.hk.bean.HDFCBankAccount;
import com.nit.hk.bean.ICICIBankAccount;
import com.nit.hk.bean.SBIBankAccount;
import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;

public class Bank_without_Multithreading {
	public static void main(String[] args) throws InvaliAmountException, InSufficientFundsException {
		BankAccount acc1 = new HDFCBankAccount();
		BankAccount acc2 = new ICICIBankAccount();
		BankAccount acc3 = new SBIBankAccount();

		acc1.deposit(5000);
		acc2.deposit(10000);
		acc3.deposit(20000);

		acc2.withdraw(7000);
		acc3.transferAmount(acc1, 3000);

		System.out.println();
		
		System.out.println("Acc1 balance: ");
		acc1.currentBalance();
		System.out.println("Acc2 balance: ");
		acc2.currentBalance();
		System.out.println("Acc3 balance: ");
		acc3.currentBalance();
	}
}
