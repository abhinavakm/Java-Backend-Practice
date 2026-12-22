class BankMain
{
	public static void main(String args[])
	{
		BankAccount acc = new BankAccount();
		acc.deposit(1000);
		
		System.out.println("Balance: "+acc.getBalance());
		// till above program works fine
		
		acc.balance = 5000;//private variable will cause compilation error
		acc.updateBalance(5000);//private method will cause compilation error
	}
}