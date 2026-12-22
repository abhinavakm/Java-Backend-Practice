class Allocate{
	
	public static void main(String args[]){
		Allocate al = new Allocate();
		int val = al.sum(4,5);
		System.out.println("Sum is " +val);
	}
	
	public int sum(int a,int b){
		int sum = 0;
		sum = a+b;
		return sum;
	}
}