package com.operators.ka;

public class TernaryOperator {
	public static void main(String[] args) {
		int marks = 35;
		
		String result = marks>90?"Excellant":marks>=70?"Good":marks>=40?"Average":"Fail";
		System.out.println(result);
	}
}

/*USE CASES OF TERNARY OPERATORS
 * Assigning Customer Categories
 * Calculating Discount ELigibility
 * Setting Transaction Status
 * 
 */
