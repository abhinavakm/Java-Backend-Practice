class Concept
{	int a = 20;
	public static void main(String args[])
	{
		Concept c1 = new Concept();
		Concept c2 = new Concept();
		
		c2.a = 60;
		//Instance variables are independent
		//Every object has its own instance variable state.
		System.out.println(c1.a);// 20
		System.out.println(c2.a);//60
	}
}