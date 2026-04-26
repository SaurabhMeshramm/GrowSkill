package Week5;

public class Books {
	
	String title;
	String author;
	static String library;
	final int isbn=101;
	
	
	
	
	static void showLibrary() {
		System.out.println("Library: City Library");
	}
	
	Books() {
		
	}
	
	Books(String title , String author) {
		this.title = title;
		this.author = author;
	}
	
	void display() {
		isbn = 9090;
		System.out.println("Title : " +title+ "\nAuthor : " +author);
	}
	
	void getDescription() {
	}
		
	public static void main (String args[]) {
		 Books b = new Books();
	        b.display();
		String bookTitle = "java programming";
		System.out.println(bookTitle.toUpperCase());
		System.out.println(bookTitle.length());
		System.out.println("Contains Java: " + bookTitle.contains("Java"));	}
}
