package com.example.demo.exception;

public class IdNotMatched extends RuntimeException {

	public IdNotMatched(int id) {
		super("Vehicle not found with id="+id);
	}
   
}
