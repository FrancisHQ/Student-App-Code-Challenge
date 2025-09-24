package com.example.studentservice.infrastructure.adapter.in.web;

import com.example.studentservice.StudentServiceApplication;
import com.example.studentservice.domain.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(classes = StudentServiceApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class StudentControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void shouldCreateStudentSuccessfully() {
        Student student = new Student("1", "Jane", "Doe", true, 22);

        webTestClient.post()
                .uri("/students")
                .bodyValue(student)
                .exchange()
                .expectStatus().isCreated();
    }

    @Test
    void shouldFailWhenIdIsDuplicate() {
        Student student = new Student("2", "John", "Smith", true, 25);

        // First save -> OK
        webTestClient.post()
                .uri("/students")
                .bodyValue(student)
                .exchange()
                .expectStatus().isCreated();

        // Second save with same ID -> Error
        webTestClient.post()
                .uri("/students")
                .bodyValue(student)
                .exchange()
                .expectStatus().isEqualTo(409) // Conflict
                .expectBody()
                .jsonPath("$.error").isEqualTo("Student with id already exists");
    }

    @Test
    void shouldGetActiveStudents() {
        Student student = new Student("3", "Alice", "Wonder", true, 19);

        webTestClient.post()
                .uri("/students")
                .bodyValue(student)
                .exchange()
                .expectStatus().isCreated();

        webTestClient.get()
                .uri("/students/active")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].firstName").isEqualTo("Alice");
    }
}
