package com.flow.src;

public class ValidOrder {
	int orderquantity = 40;

	void validateOrderQuantity(int availableStock) {
		if (orderquantity < availableStock) {
			System.out.println("Allowed to place order");
		} else {
			System.out.println("We do not have enough quantity");
		}
	}

	public static void main(String[] args) {
		ValidOrder vo = new ValidOrder();
		vo.validateOrderQuantity(30);
	}
}
