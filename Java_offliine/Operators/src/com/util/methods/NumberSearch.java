package com.util.methods;

public class NumberSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {1,2,5,6,7,8,9,10};
		
		boolean found = false;

		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] == 7) {
		        found = true;
		        break; // Stop searching once found
		    }
		}

		if (found) {
		    System.out.println("Number found");
		} else {
		    System.out.println("Number not found");
		}
	}

}
