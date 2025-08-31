package com.dailyCodeBuffer.Spring.boot.tutorial.error;

public class DepartmentNotFoundException extends Exception {
    public DepartmentNotFoundException(String message) {
        super(message);
    }
}
