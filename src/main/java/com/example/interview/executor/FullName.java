package com.example.interview.executor;

public record FullName(String firstName, String lastName) {

    public FullName(String firstName, String lastName) {
        if (!validateName(firstName)) {
            throw new IllegalArgumentException("firstName не может быть null или пустым");
        }
        if (!validateName(lastName)) {
            throw new IllegalArgumentException("lastName не может быть null или пустым");
        }
        this.firstName = firstName;
        this.lastName = lastName;
    }

    private boolean validateName(String name) {
        return name != null && !name.isBlank();
    }
}
