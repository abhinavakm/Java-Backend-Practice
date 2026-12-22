class Variation1
{
	public static void main(String [] args){
		System.out.println("real one");
		}
	
}
class Variation2
{
	//this will compile but will fail at runtime
	public void main(String [] args){System.out.println("without static");}
	
}
class Variation3
{	
//this will compile but will fail at runtime
	static void main(String [] args){System.out.println("without public");}
	
}
/*class Variation4
this will create compile error
{
	public static void int(String [] args){System.out.println("integer here");}
}*/
class Variation5
{
	static public void main(String [] args){System.out.println("swapped one");}
}