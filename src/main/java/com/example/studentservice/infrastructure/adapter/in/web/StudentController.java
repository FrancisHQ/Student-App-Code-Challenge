package com.example.studentservice.infrastructure.adapter.in.web;

import com.example.studentservice.application.port.in.StudentUseCase;
import com.example.studentservice.domain.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentUseCase studentUseCase;

    public StudentController(StudentUseCase studentUseCase) {
        this.studentUseCase = studentUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Void> saveStudent(@RequestBody Student student) {
        return studentUseCase.saveStudent(student);
    }

    @GetMapping("/active")
    public Flux<Student> getActiveStudents() {
        return studentUseCase.getActiveStudents();
    }
}
