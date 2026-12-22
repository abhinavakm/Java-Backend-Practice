class Duplicate
{
// this will not compile due to Duplicate Methods of main
	public static void main(String args[]){
		System.out.print("boo");
		
	}
	
	public static void main(String args[]){
		System.out.print("again");
	}
}