import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isIssued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        library.add(new Book("Java Programming", "James Gosling"));
        library.add(new Book("Data Structures", "Robert Lafore"));
        library.add(new Book("Database System", "C.J. Date"));

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. View All Books");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                for (int i = 0; i < library.size(); i++) {
                    Book b = library.get(i);
                    System.out.println((i+1) + ". " + b.title + " by " + b.author + " - " + (b.isIssued ? "Issued" : "Available"));
                }
            } else if (choice == 2) {
                System.out.print("Enter Book Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();
                library.add(new Book(title, author));
                System.out.println("Book Added Successfully!");
            } else if (choice == 3) {
                System.out.print("Enter Book Number to Issue: ");
                int num = sc.nextInt();
                Book b = library.get(num-1);
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("Book Issued Successfully!");
                } else {
                    System.out.println("Book Already Issued!");
                }
            } else if (choice == 4) {
                System.out.print("Enter Book Number to Return: ");
                int num = sc.nextInt();
                Book b = library.get(num-1);
                b.isIssued = false;
                System.out.println("Book Returned Successfully!");
            } else if (choice == 5) {
                System.out.println("Thank you! Developed by Fatima Naseer");
                break;
            }
        }
        sc.close();
    }
}
