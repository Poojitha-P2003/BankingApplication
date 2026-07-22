package com.iispl.exceptions;

public class InSufficientFundException extends RuntimeException{
	@Override
     public String getMessage() {
    	 return "Insufficient funds";
     }
}
