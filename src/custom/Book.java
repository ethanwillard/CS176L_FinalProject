package custom;

public class Book {
	private String title;
	private String author;
	private double price;
	private final String UNKNOWNTITLE = "Unknown Title";
	private final String UNKNOWNAUTHOR = "Unknown Author";
	private final double UNKNOWNPRICE = 0.0;
	
	public Book() {
		setTitle(UNKNOWNTITLE);
		setAuthor(UNKNOWNAUTHOR);
		setPrice(UNKNOWNPRICE);
	}
	
	public Book(String title, String author, double price) {
		setTitle(title);
		setAuthor(author);
		setPrice(price);
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setTitle(String title) {
		if(title == null || title.equals("")) {
			this.title = UNKNOWNTITLE;
		}
		else {
			this.title = title;
		}
	}
	
	public void setAuthor(String author) {
		if(author == null || author.equals("")) {
			this.author = UNKNOWNAUTHOR;
		}
		else {
			this.author = author;
		}
	}	
	
	public void setPrice(double price) {
		if(price < 0) {
			this.price = UNKNOWNPRICE;
		}
		else {
			this.price = price;
		}
	}
	
	public String getDetails() {
		return "Book Title: " + title + ", Author: " + author;
	}
	
	public void applyDiscount(double percent) {
		if (percent>0) {
			price -= price * (percent/100);
		}
	}
	
	
	
}
