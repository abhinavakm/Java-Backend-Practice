class OrderDetails
{
	public static void main (String args[])
	{
		String orderId = args[0];
		String itemName = args[1];
		
		// we are converting String to integer using Integer.parseInt()
		// If we do not pass number value in String(for which we expect number) we will get NumberFormat Exception
		
		//if we use any reserved keyword to create any variable we will get error
		int while = Integer.parseInt(args[2]);
		int try = Integer.parseInt(args[3]);
		
		int finally = price + gst;
		
		System.out.println("OrderID : "+orderId);
		System.out.println("Item Name : "+itemName);
		System.out.println("TotalPrice : "+totalPrice);
		
		
	}
}