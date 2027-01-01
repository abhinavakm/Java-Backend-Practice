package com.java.array;

public class Stationery {

	public static void main(String[] args) {
		String[] bookTitles = {"Harry Potter","Stranger Things","Game of Thrones","Prison Break"};
		int[] prices = {200,350,500,180};
		
		int length = Math.min(bookTitles.length, prices.length);
		
		for(int i=0;i<length;i++) {
			System.out.println((i+1)+":"+"Book name: "+bookTitles[i]+" and the price is: "+prices[i]);
		}
	}

}
