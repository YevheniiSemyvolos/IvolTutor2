package com.ivoltutor.model;

import java.math.BigDecimal;

public class Student {
    private final int id;
    private String firstName;
    private String lastName;
    private String email;
    private BigDecimal hourlyRate;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, BigDecimal hourlyRate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student id must be greater than 0");
        }
        this.id = id;
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setHourlyRate(hourlyRate);
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("Student first name must not be empty");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Student last name must not be empty");
        }
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Student email must not be empty");
        } else if (!email.contains("@")) {
            throw new IllegalArgumentException("Student email must contain @");
        }
        this.email = email;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(BigDecimal hourlyRate) {
        if (hourlyRate == null) {
            throw new IllegalArgumentException("Student hourly rate must not be null");
        } else if (hourlyRate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Student hourly rate must be greater than 0");
        }
        this.hourlyRate = hourlyRate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}