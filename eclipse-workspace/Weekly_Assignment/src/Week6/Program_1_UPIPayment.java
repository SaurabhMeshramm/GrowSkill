package Week6;

public class Program_1_UPIPayment extends Program_1_Payment{
	
	@Override
	void makePayment() {
		System.out.println("Paid " + amount + " usinf UPI ID : user @upi");
	}

}
