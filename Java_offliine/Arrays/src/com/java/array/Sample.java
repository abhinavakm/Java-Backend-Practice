package com.java.array;

public class Sample {
	public static void main(String[] args) {
		int arr1 [] = {1,2,3};
		int arr2 [] = {1,2,3};
		/*clone method--> creates a brand-new array object in a separate location
		 *  in heap memory and copies the values {1, 2, 3} into it.
		 */
		int arr3[] = arr1.clone();//this creates a copy of the arr1
		
		
		System.out.println(arr1 == arr2);// arr is a non primitive data type so it compares the references not the actual value
		
		System.out.println(arr1 == arr3);
		/*
		 *  arrays are objects that inherit directly from the base Object class, 
		 *  and arrays do not override the .equals() method.
		 */
		System.out.println(arr1.equals(arr3));//false
	}
}
