class Notebook
{	static int count =0;

	Notebook(){	
	count++;
	}
	public static void main(String [] args){
		Notebook n1 =  new Notebook();
		Notebook n2 =  new Notebook();
		Notebook n3 =  new Notebook();
		
		n1.count =10;
		System.out.println("Static variables are shared between objects");
		
		// if we change the value of one of the object all the values get changes because count belongs to class.
		System.out.println(n1.count);
		System.out.println(n2.count);
		System.out.println(n3.count);
		System.out.println(Notebook.count);
	}
}