import java.util.Scanner;

class DepartmentalLibrary {

    static String[] bookName = new String[100];
    static boolean[] isIssued = new boolean[100];
    static String[] issuedTo = new String[100];
    static int count = 0;

    public static void main(String args[]) {
        preloadBooks();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- DEPARTMENTAL LIBRARY MANAGEMENT ---");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    issueBook(sc);
                    break;
                case 3:
                    returnBook(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Preload initial books
    static void preloadBooks() {
        bookName[count] = "Introduction to Java";
        isIssued[count] = false;
        issuedTo[count++] = "";

        bookName[count] = "Data Structures in C";
        isIssued[count] = false;
        issuedTo[count++] = "";

        bookName[count] = "Database Management Systems";
        isIssued[count] = false;
        issuedTo[count++] = "";

        bookName[count] = "Operating System Concepts";
        isIssued[count] = false;
        issuedTo[count++] = "";

        bookName[count] = "Computer Networks";
        isIssued[count] = false;
        issuedTo[count++] = "";

        System.out.println("Preloaded " + count + " books into library.");
    }

    // Add new book
    static void addBook(Scanner sc) {
        System.out.print("Enter book name: ");
        String name = sc.nextLine();
        bookName[count] = name;
        isIssued[count] = false;
        issuedTo[count] = "";
        count++;
        System.out.println("Book added successfully.");
    }

    // Shared listing (used internally)
    static void showBooksForAction() {
        if (count == 0) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nBooks:");
        for (int i = 0; i < count; i++) {
            String status = isIssued[i] ? "Issued to " + issuedTo[i] : "Available";
            System.out.println((i + 1) + ". " + bookName[i] + " - " + status);
        }
    }

    // Issue book
    static void issueBook(Scanner sc) {
        showBooksForAction();
        System.out.print("Enter book number to issue: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > count) {
            System.out.println("Invalid book number.");
            return;
        }
        if (isIssued[num - 1]) {
            System.out.println("Book already issued.");
            return;
        }

        System.out.print("Enter student name: ");
        String student = sc.nextLine();

        isIssued[num - 1] = true;
        issuedTo[num - 1] = student;

        System.out.println("Book issued to " + student + ".");
    }

    // Return book
    static void returnBook(Scanner sc) {
        showBooksForAction();
        System.out.print("Enter book number to return: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > count) {
            System.out.println("Invalid book number.");
            return;
        }
        if (!isIssued[num - 1]) {
            System.out.println("This book is not issued.");
            return;
        }

        isIssued[num - 1] = false;
        issuedTo[num - 1] = "";

        System.out.println("Book returned successfully.");
    }
}
