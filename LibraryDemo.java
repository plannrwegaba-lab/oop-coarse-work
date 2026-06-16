import java.time.LocalDate;

public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        // Create books
        Book book1 = new Book("ISBN001", "Java Programming", "James Gosling");
        Book book2 = new Book("ISBN002", "Object Oriented Design", "Grady Booch");

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);

        // Create members
        Member member1 = new Member("M001", "John");
        Member member2 = new Member("M002", "Sarah");

        // Register members
        library.registerMember(member1);
        library.registerMember(member2);

        // Create a loan
        Loan loan1 = new Loan(
                member1,
                book1,
                LocalDate.now(),
                LocalDate.now().plusDays(14)
        );

        member1.addLoan(loan1);

        // Lend a book
        library.lendBook("ISBN001", "M001");

        // Display information
        System.out.println(book1);
        System.out.println(member1);
        System.out.println(loan1);

        // Search for a book
        System.out.println("\nSearch Result:");
        System.out.println(library.searchBookByTitle("Java Programming"));

        // Return a book
        library.returnBook("ISBN001");

        System.out.println("\nAfter Return:");
        System.out.println(book1);
    }
}

