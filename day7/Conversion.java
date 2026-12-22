class Conversion
{
	public static void main(String args[])
	{
		byte b = 120;
		byte t = 16;
		char ch = 'b';
		
		int r = 129;
		//byte u= byte)
		int a = 2345;
		float h = 678.99f;
		// here the ascii value of b is taken so that i
		System.out.println(b+ch);
		
		//here int value is converted to float value
		System.out.println(a+h);
		
		//both the byte values are converted into int
		System.out.println(b+t);
		
		//narrowing to byte retains the lowest 8 bits.
		System.out.println((byte)(r));
	}
}
