package com.example.studentservice.application.port.in;

import com.example.studentservice.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentUseCase {
    Mono<Void> saveStudent(Student student);
    Flux<Student> getActiveStudents();
}
