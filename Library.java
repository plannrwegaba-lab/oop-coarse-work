import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean lendBook(String isbn, String memberId) {

        Book selectedBook = null;
        Member selectedMember = null;

        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.isAvailable()) {
                selectedBook = book;
                break;
            }
        }

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                selectedMember = member;
                break;
            }
        }

        if (selectedBook != null && selectedMember != null) {
            selectedBook.setAvailable(false);
            return true;
        }

        return false;
    }

    public boolean returnBook(String isbn) {

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.setAvailable(true);
                return true;
            }
        }

        return false;
    }

    public Book searchBookByTitle(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }

        return null;
    }

    @Override
    public String toString() {
        return "Library [books=" + books + ", members=" + members + "]";
    }
}

