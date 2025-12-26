package com.miquelvv.rummikub.exceptions;

public class UnkownUserException extends Exception {
	//UC1
	 public UnkownUserException()
	    {
	    }
	    
	    public UnkownUserException(String message)
	    {
	        super(message);
	    }

	    public UnkownUserException(String message, Throwable cause)
	    {
	        super(message, cause);
	    }

	    public UnkownUserException(Throwable cause)
	    {
	        super(cause);
	    }

	    public UnkownUserException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
	    {
	        super(message, cause, enableSuppression, writableStackTrace);
	    }

}
