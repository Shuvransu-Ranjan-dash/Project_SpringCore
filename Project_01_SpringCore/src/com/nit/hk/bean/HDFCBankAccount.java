package com.nit.hk.bean;

import com.nit.hk.custom.exception.InSufficientFundsException;
import com.nit.hk.custom.exception.InvaliAmountException;
import com.nit.hk.sepc.BankAccount;

public class HDFCBankAccount implements BankAccount {
	private static String bankName;
	private static String branchName;
	private static String ifsc;

	private long accNum;
	private String accHName;
	private double balance;

	public HDFCBankAccount() {
		// TODO Auto-generated constructor stub
	}

	public HDFCBankAccount(long accNum, String accHName, double balance) {
		this.accNum = accNum;
		this.accHName = accHName;
		this.balance = balance;
	}

	public static String getBankName() {
		return bankName;
	}

	public static void setBankName(String bankName) {
		HDFCBankAccount.bankName = bankName;
	}

	public static String getBranchName() {
		return branchName;
	}

	public static void setBranchName(String branchName) {
		HDFCBankAccount.branchName = branchName;
	}

	public static String getIfsc() {
		return ifsc;
	}

	public static void setIfsc(String ifsc) {
		HDFCBankAccount.ifsc = ifsc;
	}

	public long getAccNum() {
		return accNum;
	}

	public void setAccNum(long accNum) {
		this.accNum = accNum;
	}

	public String getAccHName() {
		return accHName;
	}

	public void setAccHName(String accHName) {
		this.accHName = accHName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public void deposit(double amt) throws InvaliAmountException {
		if (amt == 0) {
			throw new InvaliAmountException("Ammount cannot become zero");
		}

		if (amt < 0) {
			throw new InvaliAmountException("Ammount can not be negative");
		}

		balance = balance + amt;
		alert(amt, "Credited");
	}

	@Override
	public void withdraw(double amt) throws InvaliAmountException, InSufficientFundsException {
		if (amt == 0) {
			throw new InvaliAmountException("Ammount cannot become zero");
		}

		if (amt < 0) {
			throw new InvaliAmountException("Ammount can not be negative");
		}
		if (amt > balance) {
			throw new InSufficientFundsException("Insuffucient funds");
		}
		balance = balance - amt;
		alert(amt, "Debited");
	}

	@Override
	public void currentBalance() {
		System.out.println("your current balance in HDFC is :" + balance);

	}

	@Override
	public void transferAmount(BankAccount destAcc, double amt)
			throws InvaliAmountException, InSufficientFundsException {

		this.withdraw(amt);
		destAcc.deposit(amt);
		System.out.println(amt + " is transfered to ");
	}

	private void alert(double amt, String Action) {
//		String threadName = Thread.currentThread().getName();
//		System.out.println("In " + threadName + " " + amt + " is " + Action);
		System.out.println(amt + " is " + Action + " from HDFC bank.");
		System.out.println("Total balance in HDFC is " + balance);
	}

}
