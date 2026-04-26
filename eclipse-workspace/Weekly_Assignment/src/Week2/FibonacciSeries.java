package Week2;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 20;
		int first = 0;
		int second = 1;
		for(int i = 0; i<num; i++) {
			if(first>100) {
				break;
			}
			System.out.print(first+" ");
			int third = first + second;
			first = second;
			second = third;
		}
		
		/* 0 , 1 , 1 , 2 , 3 , 5 
		 * first : 0 , second : 1
		 * third : first + second : 0 + 1
		 * first = second 
		 * second = third
		 * 
		 * newNum : first + second
		 */
	}

}
