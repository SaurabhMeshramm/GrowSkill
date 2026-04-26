package Week3;

public class Array_Is_Sorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 2, 3, 4};
		System.out.println(isSorted(arr));
	}
	
	public static boolean isSorted(int arr[]) {
		for(int i=0; i<arr.length;i++) {
			if(arr[i]<arr[i+1]) {
				return false;
			}
		}
		return true;	
	}

}
