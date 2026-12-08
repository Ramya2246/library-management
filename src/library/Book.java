package library;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean issued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }

    public void issue() {
        if (issued) {
            System.out.println("Book is already issued.");
        } else {
            issued = true;
            System.out.println("Book issued: " + title);
        }
    }

    public void giveBack() {
        if (!issued) {
            System.out.println("Book was not issued.");
        } else {
            issued = false;
            System.out.println("Book returned: " + title);
        }
    }

    public void display() {
        String status = issued ? "Issued" : "Available";
        System.out.println(id + " | " + title + " | " + author + " | " + status);
    }
}