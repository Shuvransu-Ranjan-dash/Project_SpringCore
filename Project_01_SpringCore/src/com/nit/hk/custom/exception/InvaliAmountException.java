package com.nit.hk.custom.exception;

public class InvaliAmountException extends Exception {

	private static final long serialVersionUID = 1L;

	public InvaliAmountException() {
		super();
	}

	public InvaliAmountException(String errMsg) {
		super(errMsg);
	}

	public InvaliAmountException(Exception e) {
		super(e);
	}
}
