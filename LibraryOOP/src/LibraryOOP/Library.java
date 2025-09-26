package LibraryOOP;

import java.util.ArrayList;

public class Library {
	ArrayList<Book> books = new ArrayList<Book>();

	public void addBook(Book book) {
		books.add(book);
		System.out.println("Book added: " + book);
	}

	public void showBooks() {
		if (books.isEmpty()) {
			System.out.println("No Books in the Library");
		} else {
			for (int i = 0; i < books.size(); i++) {
				System.out.println((i + 1) + ". " + books.get(i));
			}
		}
	}

	public void borrowBook(int index) {
		if (index >= 0 && index < books.size()) {
			books.get(index).borrowBook();
		} else {
			System.out.println("Invalid book number");
		}
	}

	public void returnBook(int index) {
		if (index >= 0 && index < books.size()) {
			books.get(index).returnBook();
		} else {
			System.out.println("Invalid book number.");
		}
	}
}
