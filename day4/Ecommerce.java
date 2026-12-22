class Ecommerce
{
	public static void main(String args [])
	{
		String orderId = args[0];
		String customerName = args[1];
		String itemName = args[2];
		String amount = args[3];
		String paymentMode = args[4];
		
		/*for(int i=0;i<args.length;i++){
			System.out.println(args[i]);
		}*/
		
		System.out.println("OrderId: "+orderId);
		System.out.println("Name: "+customerName);
		System.out.println("ItemName: "+itemName);
		System.out.println("Amount: "+amount);
		System.out.println("Payment Mode: "+paymentMode);
		
	}
}