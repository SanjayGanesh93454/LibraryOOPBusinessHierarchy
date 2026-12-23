
package com.library.service;

import com.library.interfaces.Borrowable;
import java.util.logging.Logger;

public class Library implements Borrowable {

    private static final Logger logger =
            Logger.getLogger(Library.class.getName());

    private boolean bookAvailable = true;

    @Override
    public void borrowBook() {

        try {
            if (!bookAvailable) {
                throw new IllegalStateException(
                        "Book is already borrowed");
            }

            bookAvailable = false;
            System.out.println("Book borrowed successfully!");

        } catch (IllegalStateException e) {
            logger.warning("Borrow error: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void returnBook() {

        try {
            if (bookAvailable) {
                throw new IllegalStateException(
                        "Book is already available");
            }

            bookAvailable = true;
            System.out.println("Book returned successfully!");

        } catch (IllegalStateException e) {
            logger.warning("Return error: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }

    public boolean isBookAvailable() {
        return bookAvailable;
    }
}
