package Week4;

public class Student extends Person {
	int marks;
	
	Student(String name , int age , int marks) {
		super(name,age);
		this.marks = marks;
	}
	
	void display() {
		System.out.println("Name: " + name + " \nAge: " +age + "\nMarks: " +marks);
	}
	
	public static void main (String args[]) {
		Student st = new Student("Saurabh",24 , 99);
		st.display();
	}
}
