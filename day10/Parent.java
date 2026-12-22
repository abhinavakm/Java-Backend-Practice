class Parent
{
	public void display() {
       System.out.println("Parent");
    }
}

class Child extends Parent
{
	private void display(int x) {
        System.out.println(x);
    }
	
	public static void main(String args[]){
		Child c1 = new Child();
		
		c1.display(10);//child is overloading the method, not overriding it. The parameter list is different.
		
	}
}
