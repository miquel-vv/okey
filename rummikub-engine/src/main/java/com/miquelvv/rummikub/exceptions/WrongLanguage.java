package com.miquelvv.rummikub.exceptions;

public class WrongLanguage extends Exception {

	 public WrongLanguage()
	    {
	    }
	    
	    public WrongLanguage(String message)
	    {
	        super(message);
	    }

	    public WrongLanguage(String message, Throwable cause)
	    {
	        super(message, cause);
	    }

	    public WrongLanguage(Throwable cause)
	    {
	        super(cause);
	    }

	    public WrongLanguage(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
	    {
	        super(message, cause, enableSuppression, writableStackTrace);
	    }
	
}
