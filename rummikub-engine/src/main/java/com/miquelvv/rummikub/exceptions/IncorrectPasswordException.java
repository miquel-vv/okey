package com.miquelvv.rummikub.exceptions;

public class IncorrectPasswordException extends Exception {
	//UC1
    public IncorrectPasswordException()
    {
    }
    
    public IncorrectPasswordException(String message)
    {
        super(message);
    }

    public IncorrectPasswordException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public IncorrectPasswordException(Throwable cause)
    {
        super(cause);
    }

    public IncorrectPasswordException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }
	
}
