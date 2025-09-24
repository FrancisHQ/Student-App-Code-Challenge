package com.example.studentservice.domain.model;

public class Student {
    private String id;
    private String firstName;
    private String lastName;
    private boolean active;
    private int age;

    public Student(String id, String firstName, String lastName, boolean active, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("El id no puede ser vacío.");
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("El nombre no puede ser vacío.");
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("El apellido no puede ser vacío.");
        if (age < 0) throw new IllegalArgumentException("La edad debe ser un número positivo");
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.active = active;
        this.age = age;
    }

    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public boolean isActive() { return active; }
    public int getAge() { return age; }
}
