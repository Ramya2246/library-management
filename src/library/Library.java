package library;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private int nextId = 1;

    public void addBook(String title, String author) {
        books.add(new Book(nextId, title, author));
        nextId++;
        System.out.println("Book added.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books yet.");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }

    public Book findById(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public void removeBook(int id) {
        Book b = findById(id);
        if (b == null) {
            System.out.println("Book not found.");
        } else {
            books.remove(b);
            System.out.println("Book removed: " + b.getTitle());
        }
    }

    public void searchByTitle(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                b.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching books.");
        }
    }
}