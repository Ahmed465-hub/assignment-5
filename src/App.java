import java.util.Scanner;
import items.*;
import member.*;

public class App {

    private final Scanner scanner = new Scanner(System.in);
    private final Library library = new Library();

    public static void main(String[] args) {
        new App().run();
    }

    public void run() {

        int choice = -1;

        do {
            System.out.println("\n===== Bayt Al Hekma Library =====");
            System.out.println("1. Add Item");
            System.out.println("2. Register Member");
            System.out.println("3. Display Items");
            System.out.println("4. Display Members");
            System.out.println("5. Borrow Item");
            System.out.println("6. Return Item");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.nextLine();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    registerMember();
                    break;

                case 3:
                    library.displayItems();
                    break;

                case 4:
                    library.displayMembers();
                    break;

                case 5:
                    borrowItem();
                    break;

                case 6:
                    returnItem();
                    break;

                case 0:
                    System.out.println("Thank you for using Bayt Al Hekma Library.");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // Add Item
    private void addItem() {

        System.out.println("\n--- Add Item ---");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        System.out.print("Choose item type: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
            System.out.print("Choose item type: ");
        }

        int type = scanner.nextInt();
        scanner.nextLine();

        if (type < 1 || type > 3) {
            System.out.println("Invalid item type.");
            return;
        }

        System.out.print("Enter catalogue ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter catalogue ID: ");
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        if (title.isBlank()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        LibraryItem item = null;

        switch (type) {

            case 1:
                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                if (author.isBlank()) {
                    System.out.println("Author cannot be empty.");
                    return;
                }

                item = new Book(id, title, author);
                break;

            case 2:
                System.out.print("Enter issue number: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid issue number.");
                    scanner.nextLine();
                    System.out.print("Enter issue number: ");
                }

                int issueNum = scanner.nextInt();
                scanner.nextLine();

                if (issueNum <= 0) {
                    System.out.println("Issue number must be positive.");
                    return;
                }

                item = new Magazine(id, title, issueNum);
                break;

            case 3:
                System.out.print("Enter duration in minutes: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid duration.");
                    scanner.nextLine();
                    System.out.print("Enter duration in minutes: ");
                }

                int duration = scanner.nextInt();
                scanner.nextLine();

                if (duration <= 0) {
                    System.out.println("Duration must be positive.");
                    return;
                }

                item = new DVD(id, title, duration);
                break;
        }

        if (library.addItem(item)) {
            System.out.println("Item added successfully.");
            System.out.println(item.getSummary());
        }
    }

   
    private void registerMember() {

        System.out.println("\n--- Register Member ---");
        System.out.println("1. Student");
        System.out.println("2. Teacher");

        System.out.print("Choose member type: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
            System.out.print("Choose member type: ");
        }

        int type = scanner.nextInt();
        scanner.nextLine();

        if (type < 1 || type > 2) {
            System.out.println("Invalid member type.");
            return;
        }

        System.out.print("Enter member ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter member ID: ");
        }

        int id = scanner.nextInt();
        scanner.nextLine();

        if (id <= 0) {
            System.out.println("ID must be positive.");
            return;
        }

        System.out.print("Enter member name: ");
        String name = scanner.nextLine().trim();

        if (name.isBlank()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        Member member;

        if (type == 1) {

            System.out.print("Enter student grade (1-12): ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid grade.");
                scanner.nextLine();
                System.out.print("Enter student grade (1-12): ");
            }

            int grade = scanner.nextInt();
            scanner.nextLine();

            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be between 1 and 12.");
                return;
            }

            member = new Student(id, name, grade);

        } else {

            System.out.print("Enter department: ");
            String department = scanner.nextLine().trim();

            if (department.isBlank()) {
                System.out.println("Department cannot be empty.");
                return;
            }

            member = new Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Member registered successfully.");
            System.out.println(member.getSummary());
        }
    }

    
    private void borrowItem() {

        System.out.println("\n--- Borrow Item ---");

        System.out.print("Enter member ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter member ID: ");
        }

        int memberId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter item catalogue ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter item catalogue ID: ");
        }

        int itemId = scanner.nextInt();
        scanner.nextLine();

        if (memberId <= 0 || itemId <= 0) {
            System.out.println("IDs must be positive.");
            return;
        }

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully.");
        }
    }

   
    private void returnItem() {

        System.out.println("\n--- Return Item ---");

        System.out.print("Enter member ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter member ID: ");
        }

        int memberId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter item catalogue ID: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID.");
            scanner.nextLine();
            System.out.print("Enter item catalogue ID: ");
        }

        int itemId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter late days: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.nextLine();
            System.out.print("Enter late days: ");
        }

        int daysLate = scanner.nextInt();
        scanner.nextLine();

        if (memberId <= 0 || itemId <= 0 || daysLate < 0) {
            System.out.println("Invalid input. Check the IDs and late days.");
            return;
        }

        double fee = library.returnItem(itemId, memberId, daysLate);

        if (fee >= 0) {
            System.out.println("Item returned successfully.");
            System.out.printf("Late fee: EGP %.2f%n", fee);
        }
    }
}
