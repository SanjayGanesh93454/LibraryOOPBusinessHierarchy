
package com.library.model;

public class Librarian extends LibraryUser {

    public Librarian(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Librarian");
    }
}
