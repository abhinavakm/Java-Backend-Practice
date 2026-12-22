package com.order.util;

public class BankAccount {
	private double balance;
	
	private void updateBalance(double amount) {
		this.balance += amount;
	}
	
	/**
	 * public method provides access to private method allowing control access to private members
	 * @param amount
	 */
	public void deposit(double amount) {
		if(amount>0) {
			updateBalance(amount);
			System.out.println("Updated balance: "+balance);
		}
	}
	
	public double getBalance() {
		return balance;
	}
}
