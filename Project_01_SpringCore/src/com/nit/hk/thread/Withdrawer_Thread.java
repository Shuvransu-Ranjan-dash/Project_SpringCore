package com.nit.hk.thread;

import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;

public class Withdrawer_Thread extends Thread {
	private BankAccount acc;
	private double amt;
	public Withdrawer_Thread(BankAccount acc, double amt, String name) {
		super(name);
		this.acc = acc;
		this.amt = amt;
	}
	@Override
	public void run() {
		try {
			acc.withdraw(amt);
		} catch (InvaliAmountException | InSufficientFundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
