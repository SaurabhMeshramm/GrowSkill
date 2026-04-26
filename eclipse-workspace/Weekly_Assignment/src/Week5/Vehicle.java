package Week5;

public class Vehicle {
	String brand;
	float speed;
	static String company = "Auto World Ltd";
	
	static void displayCompany() {
		System.out.println("Company : " +company);
	}
	
	final void engineType() {
		
	}
	
	Vehicle(String brand, float speed) {
		this.brand=brand;
		this.speed=speed;
	}
	
	void run() {
		System.out.println("Vehicle is running");
	}

}
