package com.example.studentservice.infrastructure.adapter.out.memory;

import com.example.studentservice.application.port.out.StudentRepositoryPort;
import com.example.studentservice.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStudentRepository implements StudentRepositoryPort {

    private final ConcurrentHashMap<String, Student> storage = new ConcurrentHashMap<>();

    @Override
    public Mono<Student> findById(String id) {
        return Mono.justOrEmpty(storage.get(id));
    }

    @Override
    public Mono<Void> save(Student student) {
        storage.put(student.getId(), student);
        return Mono.empty();
    }

    @Override
    public Flux<Student> findAllActive() {
        return Flux.fromIterable(storage.values())
                .filter(Student::isActive);
    }
}
