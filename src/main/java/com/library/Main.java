
package com.library;

import com.library.model.*;
import com.library.service.Library;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Main {

    private static final Logger logger =
            Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        try {
            Files.createDirectories(Path.of("logs"));

            FileHandler handler =
                    new FileHandler("logs/library.log", true);

            handler.setFormatter(new SimpleFormatter());
            logger.addHandler(handler);

        } catch (IOException e) {
            System.out.println("Log initialization failed.");
            logger.warning(e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        LibraryUser student = new Student(101, "Sanjay");
        LibraryUser librarian = new Librarian(201, "Admin");

        while (true) {

            try {
                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Student Details");
                System.out.println("2. Librarian Details");
                System.out.println("3. Borrow Book");
                System.out.println("4. Return Book");
                System.out.println("5. Check Availability");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");

                if (!scanner.hasNextInt()) {
                    scanner.nextLine();
                    throw new IllegalArgumentException(
                            "Enter a valid number");
                }

                int choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        student.displayRole();
                        System.out.println(student.getName());
                        break;

                    case 2:
                        librarian.displayRole();
                        System.out.println(librarian.getName());
                        break;

                    case 3:
                        library.borrowBook();
                        break;

                    case 4:
                        library.returnBook();
                        break;

                    case 5:
                        System.out.println(
                                library.isBookAvailable()
                                        ? "Book Available"
                                        : "Book Borrowed");
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        scanner.close();
                        return;

                    default:
                        throw new IllegalArgumentException(
                                "Invalid choice");
                }

            } catch (IllegalArgumentException e) {
                logger.warning("Input error: " + e.getMessage());
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
