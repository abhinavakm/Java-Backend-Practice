class Work1
{
	public static void main(String [] args){
		System.out.println("Real main");
		main(4);
	}
	public static void main(int x){
		System.out.println("main with integer "+x);
	}
}