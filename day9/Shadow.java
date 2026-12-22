class Shadow
{	int marks = 78;
	public static void main(String [] args){
		Shadow sh = new Shadow();
		sh.display();
	}
	//we are trying to access values of same name variables
	void display(){
		int marks = 50;
		System.out.println(marks);// this is local variable
		System.out.println(this.marks);// we use this.variablename to access instance variable.
	}
}
