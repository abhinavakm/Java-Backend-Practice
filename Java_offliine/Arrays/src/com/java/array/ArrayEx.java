package com.java.array;

public class ArrayEx {

	public static void main(String[] args) {
		int [] numbers = new int[6];
		numbers[0] = 23;
		numbers[1] = 45;
		numbers[2] = 66;
		numbers[3] = 16;
		numbers[4] = 83;
		
		System.out.println("1st number: "+numbers[0]);
		System.out.println("last number: "+numbers[4]);
		System.out.println("unallocated: "+numbers[5]);//default value 0 goes into the array
		
		for(int i:numbers) {
			System.out.print(i+" ");
		}
	}

}
