package incapsulation;

public class Library {
	private int roll_no;
private int borrowed_books;
final private int MAX_BORROW=5;
}
public void Borrowed_book() {
	if(borrowed_books<MAX_BORROW) {
		borrowed_books++;
		System.out.println("The book has borrowed");
	}
	else {
		System.out.println("Can not borrow the book more than 5");
		}
}
public void returnBook() {
	if(borrowed_books>0) {
		borrowed_books--;
		System.out.println("The book has been returned");
	}
	else {
		System.out.println("No book available to return");
	}
}
public int getBorrowed_books() {
	return borrowed_books; 
}
