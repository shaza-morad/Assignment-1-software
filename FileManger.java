import java.io.*;

public class FileManger {

    public static void saveBooks(bookstore library) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("books.txt"))) {
            for (Book b : library.getBooks()) {
                writer.write(b.getId() + "," + b.getTitle());
                writer.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public static void loadBooks(bookstore library) {
        try (BufferedReader reader = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                library.addBook(new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        "Unknown"));
            }
        } catch (Exception e) {}
    }
}