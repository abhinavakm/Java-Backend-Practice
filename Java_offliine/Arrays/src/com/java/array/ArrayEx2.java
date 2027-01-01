package com.java.array;

public class ArrayEx2 {
	public static void main(String[] args) {
		int num1[] = {}; //empty array initialization. Array size is zero here
		//num1 = {2,4,5}; this will give error as not properly initialized
		
		
		//System.out.println(num1[0]);ArrayindexoutofBound exception
		
		int num2[] =new int[4];//Array creation using size
		
		num2 = new int[]{5,5,6,5}; //num2 is assigned to new array
		for(int i:num2) {
			System.out.println(i);
		} 
		
	}
}
