package com.flow.src;

public class LoopStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String cities[] = { "Bengaluru", "Chennai", "Bhubaneswar", "Hyderabad", "Pune", "Kolkata", "Ahmedabad" };
		System.out.println("total elements are : " + cities.length);

		for (int index = 0; index < cities.length; index++) {
			String currentElement = cities[index];
			if (currentElement.startsWith("B")) { //
				System.out.println(currentElement);
			}
		}
	}

}
