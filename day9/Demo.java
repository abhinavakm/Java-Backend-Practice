class Demo
{	static int a =100;
	int b = 79;
	public static void main(String args[])
	{
		new Demo().showDemo();
	}
	// instance method can access static variables
	void showDemo()
	{
		System.out.println(a);
		System.out.println(b);
	}
}