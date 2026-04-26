package Week3;

public class Array_Smallest_Element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {2,5,7,9,10,99};
        int smallest = arr[0];
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<smallest) {
				smallest = arr[i];
			}
		}
		
		int secondSmallest = Integer.MAX_VALUE;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]>smallest && arr[i]<secondSmallest) {
				secondSmallest=arr[i];
			}
		}
		
		if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println("No second smallest (all elements same)");
        } else {
            System.out.println("Second Smallest: " + secondSmallest);
        }
	}

}
