import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        System.out.print("Admin password: ");
        if (!sc.nextLine().equals("shaza0274")) {
            System.out.println("Access denied.");
            return;
        }
        library.addBook(new Book(101, "Java Programming", "shaza"));
        library.addBook(new Book(102, "Clean Code", "Robert Martin"));
        library.addBook(new Book(103, "The Hobbit", "J.R.R. Tolkien"));
        library.addBook(new Book(104, "Harry potter", "J.K Rowling"));
        library.addBook(new Book(105, "pride & prejudice", "jane Austen"));
        
        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Search & Check Availability");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Show All Books");
            System.out.println("7. Exit");
            System.out.print("Enter your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String title = sc.nextLine();
                    System.out.print("Enter Author: "); String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 2:
                    System.out.print("Member ID: "); int mid = sc.nextInt(); sc.nextLine();
                    System.out.print("Member Name: "); String name = sc.nextLine();
                    library.registerMember(new Member(mid, name));
                    break;
                case 3:
                    System.out.print("Search Title/Author: ");
                    library.searchBook(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter Book ID to borrow: ");
                    library.borrowBook(sc.nextInt());
                    break;
                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int rid = sc.nextInt();
                    System.out.print("How many days late? (0 if on time): ");
                    int late = sc.nextInt();
                    library.returnBook(rid, late);
                    break;
                case 6:
                    library.showAllBooks();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("your choice is not valid"); 
                       
            }
        }
    }
}