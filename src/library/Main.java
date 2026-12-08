package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Search by Title");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    library.addBook(title, author);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter book id to issue: ");
                    int issueId = Integer.parseInt(sc.nextLine().trim());
                    Book toIssue = library.findById(issueId);
                    if (toIssue == null) {
                        System.out.println("Book not found.");
                    } else {
                        toIssue.issue();
                    }
                    break;

                case 4:
                    System.out.print("Enter book id to return: ");
                    int returnId = Integer.parseInt(sc.nextLine().trim());
                    Book toReturn = library.findById(returnId);
                    if (toReturn == null) {
                        System.out.println("Book not found.");
                    } else {
                        toReturn.giveBack();
                    }
                    break;

                case 5:
                    System.out.print("Enter book id to remove: ");
                    int removeId = Integer.parseInt(sc.nextLine().trim());
                    library.removeBook(removeId);
                    break;

                case 6:
                    System.out.print("Enter title keyword: ");
                    library.searchByTitle(sc.nextLine());
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}