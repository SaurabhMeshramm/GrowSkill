package Week2;

public class DigitTransformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n = 57243;
	        int position = 1;
	        int result = 0;
	        int multiplier = 1;

	        while (n > 0) {
	            int digit = n % 10; // get last digit

	            // Apply rules
	            if (position % 2 != 0) { // odd position
	                if (digit <= 4) {
	                    digit = digit * 2;
	                }
	                // else keep same
	            } else { // even position
	                digit = 1;
	            }

	            // Build new number
	            result = result + (digit * multiplier);

	            multiplier = multiplier * 10;
	            n = n / 10;
	            position++;
	        }

	        System.out.println("Output: " + result);
	    }
	}