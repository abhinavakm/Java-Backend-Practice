class Bag {
	static int count =0;
	Bag(){
		count++;
	}
	void display()
	{
		System.out.println("Total objects: "+count);
	}
	
	public static void main (String args[])
	{
		Bag b1 = new Bag();
		Bag b2 = new Bag();
		Bag b3 = new Bag();
		
		b3.display();
	}
}