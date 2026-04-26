package Week5;

public class Ebook extends Books{
	
	String fileSize;
	
	Ebook(String title , String author , String fileSize) {
		super(title , author);
		this.fileSize = fileSize;
	}
	
	void display() {
		super.display();
		System.out.println("File Size : "+fileSize);
	}
	
	@Override
	void getDescription() {
		super.getDescription();
		System.out.println("This is physcial book\nThis is electronic book");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Ebook e = new Ebook("Atomic Habits","James Clear","5 MB");
		e.display();
		e.getDescription();
		Books.showLibrary();
	}

}
