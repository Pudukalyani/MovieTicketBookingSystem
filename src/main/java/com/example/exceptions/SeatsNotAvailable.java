package com.example.exceptions;

public class SeatsNotAvailable extends RuntimeException {
	private static final long serialVersionUID = 1497113945165128412L;
	public SeatsNotAvailable() 
	{
		super("Required Seats Are Not Available");
}

}
