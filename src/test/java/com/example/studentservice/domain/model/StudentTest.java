package com.example.studentservice.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldCreateValidStudent() {
        Student student = new Student("1", "John", "Doe", true, 20);
        assertEquals("1", student.getId());
        assertEquals("John", student.getFirstName());
        assertEquals("Doe", student.getLastName());
        assertTrue(student.isActive());
        assertEquals(20, student.getAge());
    }

    @Test
    void shouldThrowExceptionWhenIdIsEmpty() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> new Student("", "John", "Doe", true, 20));
        assertEquals("No se pudo registrar al alumno.", ex.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenFirstNameIsEmpty() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> new Student("1", "", "Doe", true, 20));
        assertEquals("El nombre no puede ser vacío.", ex.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenAgeIsNegative() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> new Student("1", "John", "Doe", true, -5));
        assertEquals("La edad debe ser un número positivo", ex.getMessage());
    }
}
