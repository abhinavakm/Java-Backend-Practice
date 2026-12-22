class Direction{
	
	public static void main(String args[]){
		Direction al = new Direction();
		String val = al.oppose("East");
		System.out.println("Opposite direction is " +val);
	}
	
	public String oppose(String dir){
		if(dir.equals("North")){
			return("South");
		}
		else if(dir.equals("South")){
			return("North");
		}
		else if(dir.equals("West")){
			return("East");
		}
		else if(dir.equals("East")){
			return("West");
		}
		return "Invalid Direction";
	}
}