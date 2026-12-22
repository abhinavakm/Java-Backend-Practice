class Order
{
	//default scope: now it this method can be called by other classes within same package
	void validateQuantity()
	{	int quantity = 5;
		if(quantity<6){
			System.out.println("Ineligible for the order");
		}
	}
	public static void main(String args[]){
		Order od = new Order();
		od.validateQuantity();
	}
	
}