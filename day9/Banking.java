class Banking
{	int balance = 200; //instance variable belongs to the object
	static int gst =18; //static belongs to class(common to all the objects)
	public void doTransaction(){
		
		System.out.println("Doing TXN: "+balance);
	}
}