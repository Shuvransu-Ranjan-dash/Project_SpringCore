package com.nit.hk.thread;

import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;

public class Depositer_Thread extends Thread {
	private BankAccount acc;
	private double amt;
	
	public Depositer_Thread(BankAccount acc, double amt, String name) {
		super(name);
		this.acc = acc;
		this.amt = amt;
	}

	@Override
	public void run() {
		try {
			acc.deposit(amt);
		} catch (InvaliAmountException e) {
			System.out.println(e.getMessage());
		}
	}
}
