
package com.library.model;

public class Student extends LibraryUser {

    public Student(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Student");
    }
}
