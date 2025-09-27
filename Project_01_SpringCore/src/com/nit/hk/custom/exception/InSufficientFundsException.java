package com.nit.hk.custom.exception;

public class InSufficientFundsException extends Exception {

	private static final long serialVersionUID = -2005051432405279266L;
	
	public InSufficientFundsException() {
		super();
	}
	
	public InSufficientFundsException(String errMsg) {
		super(errMsg);
	}
	
	public InSufficientFundsException(Exception e) {
		super(e);
	}
	
}
