class TypeofData
{	
	byte j = 127;
	short s = 2300;
	int i = 640000;
	long l = 670000000L;
	float f = 2807.66f;
	double d = 12345.0099099;
	char ch = 'f';
	boolean bo = false;
	public static void main(String args[])
	{
		TypeofData td = new TypeofData();
		td.display();
	}
	
	private void display()
	{	//here if we typecast as byte than we get a byte value else by default it converts to int value
		System.out.println("Byte value "+(byte)(j+1));
		System.out.println("Short value "+s);
		System.out.println("Int value "+i);
		System.out.println("Long value "+l);
		System.out.println("Float value "+f);
		System.out.println("Double value "+d);
		System.out.println("Char value "+ch);
		System.out.println("Boolean value "+bo);
	}
}