package com.nit.hk.user;

import com.nit.hk.bean.HDFCBankAccount;
import com.nit.hk.bean.ICICIBankAccount;
import com.nit.hk.bean.SBIBankAccount;
import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;
import com.nit.hk.thread.Depositer_Thread;
import com.nit.hk.thread.Transfer_Thread;
import com.nit.hk.thread.Withdrawer_Thread;

public class Bank_with_Multithreading {
	public static void main(String[] args) throws InvaliAmountException, InSufficientFundsException, InterruptedException {
		
		BankAccount acc1 = new HDFCBankAccount();
		BankAccount acc2 = new ICICIBankAccount();
		BankAccount acc3 = new SBIBankAccount();

		Depositer_Thread dt1 = new Depositer_Thread(acc1, 5000,"acc1");
		Depositer_Thread dt2 = new Depositer_Thread(acc2, 10000,"acc2");
		Depositer_Thread dt3 = new Depositer_Thread(acc3, 20000,"acc3");
		
		Withdrawer_Thread wt1 = new Withdrawer_Thread(acc2, 7000,"acc2");
		
		Transfer_Thread th1 = new Transfer_Thread(acc1, 3000);
		
		System.out.println();
		
		dt1.start();
		dt2.start();
		dt3.start();
		wt1.start();
		th1.start();
		
		System.out.println();
		
		Thread.sleep(2000);
		
		System.out.println("Acc1 balance: ");
		acc1.currentBalance();
		System.out.println("Acc2 balance: ");
		acc2.currentBalance();
		System.out.println("Acc3 balance: ");
		acc3.currentBalance();
	}
}
