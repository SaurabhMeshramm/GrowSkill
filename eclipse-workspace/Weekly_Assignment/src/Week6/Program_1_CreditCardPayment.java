package Week6;

public class Program_1_CreditCardPayment extends Program_1_Payment {
	
	@Override
	void makePayment() {
		System.out.println("Paid " + amount + " using Credit card ending with 1234");
	}

}
