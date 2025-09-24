package com.example.studentservice.application.service;

import com.example.studentservice.application.port.out.StudentRepositoryPort;
import com.example.studentservice.domain.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.*;

class StudentServiceTest {

    private StudentRepositoryPort repository;
    private StudentService service;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepositoryPort.class);
        service = new StudentService(repository);
    }

    @Test
    void shouldSaveNewStudent() {
        Student student = new Student("1", "John", "Doe", true, 20);

        when(repository.findById("1")).thenReturn(Mono.empty());
        when(repository.save(student)).thenReturn(Mono.empty());

        StepVerifier.create(service.saveStudent(student))
                .verifyComplete();

        verify(repository, times(1)).save(student);
    }

    @Test
    void shouldFailWhenStudentAlreadyExists() {
        Student student = new Student("1", "John", "Doe", true, 20);

        when(repository.findById("1")).thenReturn(Mono.just(student));

        StepVerifier.create(service.saveStudent(student))
                .expectError(IllegalStateException.class)
                .verify();

        verify(repository, never()).save(any());
    }
}
