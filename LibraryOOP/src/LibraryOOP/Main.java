package LibraryOOP;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		Library library = new Library(); // Obj

		while (true) {
			System.out.println("\n=== Library Menu ===");
			System.out.println("1. Add Books");
			System.out.println("2. Show Books");
			System.out.println("3. Borrow Books");
			System.out.println("4. Return Books");
			System.out.println("5. Exit");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.println("Enter how many books you like to add");
				int bookNumAdd = sc.nextInt();
				sc.nextLine();
				for (int i = 0; i < bookNumAdd; i++) {
					System.out.print("Enter Book Title: ");
					String title = sc.nextLine();
					System.out.print("Enter Book Author: ");
					String author = sc.nextLine();
					Book newBook = new Book(title, author);
					library.addBook(newBook);
				}
				break;
			case 2:
				library.showBooks();
				break;
			case 3:
				library.showBooks();
				System.out.println("Enter a book number to borrow");
				int bookNum = sc.nextInt() - 1;
				library.borrowBook(bookNum);
				break;
			case 4:
				library.showBooks();
				System.out.println("Enter a book number to return");
				int bookNumReturn = sc.nextInt() - 1;
				library.returnBook(bookNumReturn);
				break;
			case 5:
				System.out.println("Exiting....");
				for (int i = 0; i < 5; i++) {
					System.out.println("*");
					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				System.exit(0);
				break;
			}
		}
	}
}
