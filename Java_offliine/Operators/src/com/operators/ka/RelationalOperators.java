package com.operators.ka;
/**
 * This covers different types of relational operators/ Comparison operators
 */
public class RelationalOperators {
	public static void main(String[] args) {
		int he = 2;
		int fe = -3;
		int we = 4;
		
		String a = new String ("Hello");
		String b = new String("Hello");
		System.out.println(he==fe);
		System.out.println(he!=fe);
		System.out.println(he>fe);
		System.out.println(he<fe);
		System.out.println(he>=we);
		System.out.println(he<=we);
		
		System.out.println(a==b);// Compares the references
	}
}
