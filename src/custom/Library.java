package custom;

import java.util.ArrayList;

public class Library {
	private ArrayList<Book> books;
	
	public Library() {
		books = new ArrayList<>();
	}
	
	public void addBook(Book book) {
		if(book != null) {
			books.add(book);
		}
	}
	
	public void listBooks() {
		if(books.isEmpty()) {
			System.out.println("Your library is empty");
		}
		
		else {
			for(Book book: books) {
				System.out.println(book.getDetails());
			}
		}
	}

}
