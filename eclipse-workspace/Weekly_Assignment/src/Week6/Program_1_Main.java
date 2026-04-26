package Week6;

public class Program_1_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Program_1_Payment p = new Program_1_CreditCardPayment();
		p.amount = 5000;
		p.paymentDetails();
		p.makePayment();
		
		System.out.println();
		
		Program_1_Payment p2 = new Program_1_CreditCardPayment();
		p2.amount = 15000;
		p2.paymentDetails();
		p2.makePayment();
		
	}

}
