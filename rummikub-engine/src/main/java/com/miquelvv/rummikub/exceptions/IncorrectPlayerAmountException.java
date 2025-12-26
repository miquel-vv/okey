package com.miquelvv.rummikub.exceptions;

public class IncorrectPlayerAmountException extends RuntimeException {
	//UC1
    public IncorrectPlayerAmountException()
    {
    }
    
    public IncorrectPlayerAmountException(String message)
    {
        super(message);
    }

    public IncorrectPlayerAmountException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public IncorrectPlayerAmountException(Throwable cause)
    {
        super(cause);
    }

    public IncorrectPlayerAmountException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
