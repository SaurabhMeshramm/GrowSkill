package Week2;

public class Prime_Factor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 60;
		for(int i=2; i<=num/2; i++) {
			if(num%i==0) {
				boolean isPrime = true;
				for(int j = 2; j<=i/2; j++) {
					if(i%j==0) {
						isPrime=false;
						break;

					}
				}
				if(isPrime) {
					System.out.print(i + ", ");
				}
				
			}
		}
	}

}
