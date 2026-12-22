class Calculation {
	
	public static void main(String args []){
		String operation = args[0];
		if(operation.equals("add")){
			System.out.println("Addition to be performed");
		}
		else if(operation.equals("sub")){
			System.out.println("Subtraction to be performed");
		}
		else if(operation.equals("mul")){
			System.out.println("Multiply to be performed");
		}
	}
}