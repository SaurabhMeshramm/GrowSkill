package Week1;

public class Data_Types {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		float marks = (float) 87.6;
		int intMarks = (int)marks;
		char charMarks = (char)intMarks;
		System.out.println("ASCII of charMarks : "+charMarks);
		System.out.println("Int : " + (int)marks);
		System.out.println("double : " +(double)marks);
		System.out.println("float : " + marks);
		
		char ch = 'A';
		System.out.println("ASCII value of ch : " + (int) ch);
		int AsciiCh = ch + 5;
		System.out.println("AsciiCh : " + (int) AsciiCh);	
		
	}

}
