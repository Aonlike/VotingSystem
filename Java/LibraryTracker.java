import java.util.Scanner;
public class LibraryTracker{
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);


    String[] books = {"Python", "Gifted Hands", "Harry Potter", "Tom and Jerry", "Clean Code"};
    boolean[] isBorrowed = {false, false, false, false, false};
    boolean running = true;

    while (running){
	 System.out.println("Welcome to the Library!");
         System.out.println("1. View all books");
         System.out.println("2. Borrow a book");
         System.out.println("3. Return a book");
         System.out.println("4. Exit");
         System.out.print("Choose an option (1-4): ");
         int option = input.nextInt();
	   if (option == 1) {
                System.out.println("Book List:");
                for (int i = 0; i < books.length; i++) {
                    String status = isBorrowed[i] ? "Borrowed" : "Available";
                    System.out.println((i + 1) + ". " + books[i] + " - " + status);
           }
		}

	   else if(option == 2)
	   {
		System.out.print("Borrow a book: ");
		int bookNumber = input.nextInt();
		int index = bookNumber - 1;
		
		if (index >= 0 && index < books.length)
		{
                    if (!isBorrowed[index])
			{
                        isBorrowed[index] = true;
                        System.out.println("You borrowed" + books[index]);
			}
		    else
			{System.out.println("This book is borrowed");}
		}
		else
		 {
		   System.out.println("Invalid book number.");
		 }
		
	  }
	else if (option == 3) {
                System.out.print("Return a book borrowed: ");
                int bookNumber = input.nextInt();
                int index = bookNumber - 1;

                if (index >= 0 && index < books.length) {
                    if (isBorrowed[index]) {
                        isBorrowed[index] = false;
                        System.out.println("You returned" + books[index]);
                    } else {
                        System.out.println("That book wasn’t borrowed.");
                    }
                } else {
                    System.out.println("Invalid book number.");
                }
            }
	else if (option == 4) {
                System.out.println("Goodbye!Have a goodday.");
                running = false;
            }
	else {
                System.out.println("Please choose a number between 1 and 4.");
            }
  }
}
}
