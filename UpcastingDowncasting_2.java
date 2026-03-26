package Week1;


public class UpcastingDowncasting_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		float marks = 97.8f;
		System.out.println("Converted to Float : " +marks);
		
		double doubleMarks = 97.8;
		System.out.println("Converted to double : " + doubleMarks);
		
		int intMarks = (int) 97.8f; 
		System.out.println("Converted to int : " + intMarks);
		
		char stringMarks = (char) 97.8f;
		System.out.println("Character value : " +stringMarks);
		
	}

}
