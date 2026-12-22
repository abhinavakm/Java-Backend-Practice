class Book
{
	public static void main(String [] args){
		/*calling static method will give compile error*/
		hello();
	}
	void hello(){
		System.out.println("This will print hello");
	}
}