package Week6;

public abstract class Program_1_Payment {
	int amount;
	void paymentDetails() {
		System.out.println("Program_1_Payment Amount : "+amount);
	}
	abstract void makePayment();
}
