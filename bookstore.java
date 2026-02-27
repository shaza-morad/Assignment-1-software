import java.util.ArrayList;

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }

    
    public void searchBook(String query) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(query) || b.getAuthor().equalsIgnoreCase(query)) {
                System.out.println("Found: " + b);
                System.out.println(b.isAvailable() ? "✅ Yes, you can borrow." : "❌ Not available right now.");
                found = true;
            }
        }
        if (!found) System.out.println("No book found matching: " + query);
    }

    
    public void borrowBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                if (b.isAvailable()) {
                    b.setAvailable(false);
                    System.out.println("Success! You have borrowed " + b.getTitle());
                } else {
                    System.out.println("Sorry, this book is already out.");
                }
                return;
            }
        }
        System.out.println("Error: Book ID not found.");
    }

    public void returnBook(int bookId, int daysLate) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                b.setAvailable(true);
                System.out.print("Book returned: " + b.getTitle());
                
                
                if (daysLate > 0) {
                    double fee = daysLate * 5.0; // $5 per day
                    System.out.println(" | ⚠️ Late fee applied: $" + fee);
                } else {
                    System.out.println(" | Returned on time.");
                }
                return;
            }
        }
        System.out.println("Error: Cannot return a book that doesn't exist in our system.");
    }

    public void showAllBooks() {
        if (books.isEmpty()) System.out.println("Library is empty.");
        for (Book b : books) System.out.println(b);
    }
}