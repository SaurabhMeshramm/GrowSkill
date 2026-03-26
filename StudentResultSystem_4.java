package Week1;

public class StudentResultSystem_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int sub1=99;
		int sub2=60;
		int sub3=70;
		int sub4=80;
		int sub5=90;
		
		int total = 0;
		int percentage=0;
		
		if(sub1<33 || sub2<33 || sub3<33 || sub4<33 || sub5<33) {
			System.out.println("Result : Failed\nGrade : F");
		} else {
			System.out.println("Result : Pass");
			total = sub1+sub2+sub3+sub4+sub5;
			percentage = total/5; 
			System.out.println("Percentage : " +percentage);
		} if(percentage>90) {
			System.out.println("Grade : A+");
		} else if (percentage>75 && percentage<89) {
			System.out.println("Grade : A");
		} else if(percentage>60 && percentage<74) {
			System.out.println("Grade : B");
		}else if(percentage>50 && percentage<64) {
			System.out.println("Grade : C");
		} else if(percentage>33 && percentage<49) {
			System.out.println("Grade : D");
		}
	}

}
