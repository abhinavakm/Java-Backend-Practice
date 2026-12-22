class OrderInfo
{	
	short amount = 1278; 
	byte tax = 100;
	
	public static void main(String[]args)
	{	
		System.out.println("-Start-");
		OrderInfo ord = new OrderInfo(); // creating object of OrderInfo
		ord.getBalance();// calling the private method "getBalance" with the help of object
		System.out.println("-End-");
	}
	
	private void getBalance()
	{
		System.out.println("Amount:" +amount);
		System.out.println("Tax:" +tax);
		System.out.println("Final Amount:" +(amount+tax));
	}
}