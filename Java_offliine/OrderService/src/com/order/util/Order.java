package com.order.util;

public class Order {
	public void placeOrder(String itemName, String desc,int price, int gst)
	{
		System.out.println("Order getting placed:");
		System.out.println("Item: "+itemName);
		System.out.println("Description: "+desc);
		
		int finalPrice = price + (price*gst)/100;
		System.out.println("Final price with taxes: "+finalPrice);
	}

}