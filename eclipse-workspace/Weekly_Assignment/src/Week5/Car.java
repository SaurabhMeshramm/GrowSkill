package Week5;

public class Car extends Vehicle{
	String fuelType;
	
	Car(String brand , float speed , String fuelType) {
		super(brand , speed);
		this.fuelType=fuelType;
	}
	
	void run() {
		super.run();
		System.out.println("Car is running smoothly");
	}
	
//	void engineType() {
//		
//	}
	
	public static void main (String args[]) {
		Car c = new Car("Hyundai",120,"Petrol");
		System.out.println("Brand : " +c.brand);
		System.out.println("Brand : " +c.speed);
		System.out.println("Brand : " +c.fuelType);
		c.run();
		c.displayCompany();
		
		String brandName = "hyundai";
		String reversed = new StringBuilder(brandName).reverse().toString(); 
		System.out.println("Reversed : " +reversed);
		System.out.println(brandName.replace("y", "*").replace("a" ,"*").replace("i" , "*"));
		System.out.println("Equality : " + brandName.equalsIgnoreCase("Hyundai"));

	}
}
