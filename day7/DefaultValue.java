class DefaultValue
{
	byte a;
	int b;
	short c;
	long l;
	float f;
	double d;
	char ch;
	boolean bool;
	
	public static void main(String args[]){
		DefaultValue obj = new DefaultValue();
		System.out.println(obj.a);
		System.out.println(obj.b);
		System.out.println(obj.c);
		System.out.println(obj.l);
		System.out.println(obj.f);
		System.out.println(obj.d);
		System.out.println((int)obj.ch);
		System.out.println(obj.bool);
	}
}