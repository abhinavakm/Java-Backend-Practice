class Wrestle{
	
	public static void main(String args[]){
		Wrestle al = new Wrestle();
		String val = al.move("Rob Van Dam");
		System.out.println(val);
	}
	
	public String move(String name){
		if(name.equals("Brock Lesnar")){
			return("F5");
		}
		else if(name.equals("Rob Van Dam")){
			return("5 star Frog Splash");
		}
		else if(name.equals("CM Punk")){
			return("Go To Sleep");
		}
		return "None";
		
	}
}