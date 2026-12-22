package com.operators.ka;

/**
 * This class covers unary operators
 */
public class UnaryOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = Integer.parseInt(args[0]);
		boolean b = false;
		System.out.println(-a);// unary minus
		System.out.println(a++);//post increment
		System.out.println(++a);//pre increment
		System.out.println(a--);//post decrement
		System.out.println(--a);//pre increment
		System.out.println(!b);// logical not operator
		
	}

}
