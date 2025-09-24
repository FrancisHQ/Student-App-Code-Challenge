package com.example.studentservice.application.port.out;

import com.example.studentservice.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentRepositoryPort {
    Mono<Student> findById(String id);
    Mono<Void> save(Student student);
    Flux<Student> findAllActive();
}
