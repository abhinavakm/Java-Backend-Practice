package com.operators.ka;

public class ValidateOrderQuantity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Taking input from command line argument
		// using parseint method to convert String to int
		int orderQuantity = Integer.parseInt(args[0]);
		
		
		System.out.println("Check if user can place order:");
		
		if(orderQuantity>=1 && orderQuantity<=6) {
			System.out.println("User can place order. ");
		}else {
			System.out.println("User cannot place order. ");
		}
			
	}

}
