package Week4;

public class Employee {
	
	int id;
	String name;
	double basicSalary;
	
	Employee(int id , String name, double basicSalary) {
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
	}
	
	 double calculateSalary() {
		float hra;
		float bonus;
		double totalSalary;
		
		hra = (float) (20 * basicSalary/100);
		bonus = (float) (10 * basicSalary/100);
		totalSalary = hra + bonus + basicSalary;
		return totalSalary;
		}
	
	void display() {
		System.out.println("Id:" + id + "\nName:" + name + "\nBasic Salary :"+basicSalary +"\nTotal Salary : "+calculateSalary());
	}
	
	public static void main (String args[]) {
		Employee e = new Employee(1 , "Sauarbh" , 120000);
		e.display();
	}

}
