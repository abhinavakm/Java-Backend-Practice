package com.util.methods;

public class BreakExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String [] products = {"apple16", "samsung", "lg","nokia","tata","apple16","samsung34","apple16"};
		
		for(int i=0;i<products.length;i++) {
			if(products[i]== "apple16") {
				System.out.println("Product is found at "+i+" index");
				break;
			}
		}
	}

}
