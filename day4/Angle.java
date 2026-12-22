class AngleInfo{
	public static void main(String args[]){
		String side = args[0];
		if (side.equals("3")){
			System.out.println("The polygon is a triangle");
		}
		else if(side.equals("4")){
			System.out.println("The polygon is a square");
		}
		else if(side.equals("5")){
			System.out.println("The polygon is a pentagon");
		}
		
	}
}