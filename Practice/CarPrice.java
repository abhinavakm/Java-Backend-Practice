class Car {
	
	void calculatePrice(){
		int price = 2300;
		int discount = 20;
		
		int final_price = (100-discount)*price/100;
		System.out.println("Final price of car priced at "+price+" and discount of "+discount+" is: "+final_price);
	}
	public static void main(String args[]){
		Car c1 = new Car();
		c1.calculatePrice();
	}
}