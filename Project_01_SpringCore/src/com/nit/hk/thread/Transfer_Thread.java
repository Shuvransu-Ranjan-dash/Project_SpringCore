package com.nit.hk.thread;

import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;

public class Transfer_Thread extends Thread{
	private BankAccount Destacc;
	private double amt;
	
	public Transfer_Thread(BankAccount destacc, double amt) {
		Destacc = destacc;
		this.amt = amt;
	}
	
	@Override
	public void run() {
		try {
			Destacc.transferAmount(Destacc, amt);
		} catch (InvaliAmountException | InSufficientFundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
