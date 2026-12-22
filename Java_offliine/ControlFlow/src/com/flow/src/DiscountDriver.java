package com.flow.src;

public class DiscountDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int price = Integer.parseInt(args[0]);
		
		Discount dis = new Discount();
		int finalAmount = dis.applyDiscount(price);
		
		System.out.println("Fare: "+price+ " and after discount: "+finalAmount);
	}

}
