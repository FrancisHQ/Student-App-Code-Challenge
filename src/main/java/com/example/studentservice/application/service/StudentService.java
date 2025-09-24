package com.example.studentservice.application.service;

import com.example.studentservice.application.port.in.StudentUseCase;
import com.example.studentservice.application.port.out.StudentRepositoryPort;
import com.example.studentservice.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class StudentService implements StudentUseCase {

    private final StudentRepositoryPort repository;

    public StudentService(StudentRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Void> saveStudent(Student student) {
        return repository.findById(student.getId())
                .flatMap(existing -> Mono.<Void>error(new IllegalStateException("Student with id already exists")))
                .switchIfEmpty(repository.save(student));
    }

    @Override
    public Flux<Student> getActiveStudents() {
        return repository.findAllActive();
    }
}
