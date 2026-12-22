package com.operators.ka;

public class Driver {
	
	public static void main(String[] args) {
		int age = Integer.parseInt(args[0]);
		
		int maxAge = 28;
		int minAge = 10;

		//OR operator
		boolean result1 = ((age> minAge) || (age <maxAge));
		
		//AND operator
		//&& is Conditional and : 
		//This is a circuit breaker it evaluates left side only if it is false and skips right side
		boolean result2 = ((age> minAge) && (age <maxAge));
		System.out.println(result1);
		
		System.out.println(result2);
		
		//& is Bitwise and logical and (This evaluates both the sides
		System.out.println(age<maxAge & age>minAge); 
		
		
	}
}

/*
 * Real-time use case: Null checks, validating API responses, 
 * user permissions, and checking whether a user is eligible for a transaction.
 */