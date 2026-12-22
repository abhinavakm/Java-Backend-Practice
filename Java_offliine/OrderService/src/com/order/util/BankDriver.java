package com.order.util;

public class BankDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount ba = new BankAccount();
		ba.deposit(2000);
		System.out.println("balance: "+ba.getBalance());
		
		//ba.balance = 2800;//this will give compile time error
		//ba.updateBalance(7000);//this will give compile time error
	}

}
