package LibraryOOP;

public class Book {
	private String title;
	private String author;
	private boolean isBorrowed;

	// Only define the title, author
	public Book(String title, String author) {
		this.title = title;
		this.author = author;
		this.isBorrowed = false;
	}

	// Define the isBorrowed
	public Book(String title, String author, boolean isBorrowed) {
		this.title = title;
		this.author = author;
		this.isBorrowed = isBorrowed;
	}

	public void borrowBook() {
		if (!isBorrowed) {
			isBorrowed = true;
			System.out.println("You borrowed a book " + title + " Author is " + author);
		} else {
			System.out.println("Sorry the book is already borrowed " + title);
		}
	}

	public void returnBook() {
		if (isBorrowed) {
			isBorrowed = false;
			System.out.println("Book returned Successfully " + title + " Author is " + author);
		} else {
			System.out.println("The book was not borrwed ");
		}
	}

	public boolean isBorrowed() {
		return isBorrowed;
	}

	@Override
	public String toString() {
		/*
		String status;
		if (isBorrowed) {
			status = "Available";
		} else {
			status = "Borrowed";
		}
		*/
		return title + " by " + author + (isBorrowed ? " (Borrowed)" : " (Available)");
	}

}