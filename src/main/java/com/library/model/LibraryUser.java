
package com.library.model;

public abstract class LibraryUser {

    private int userId;
    private String name;

    public LibraryUser(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public abstract void displayRole();
}
