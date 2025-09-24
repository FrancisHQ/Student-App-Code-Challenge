package com.example.studentservice.infrastructure.config;

import com.example.studentservice.application.port.in.StudentUseCase;
import com.example.studentservice.application.port.out.StudentRepositoryPort;
import com.example.studentservice.application.service.StudentService;
import com.example.studentservice.infrastructure.adapter.out.memory.InMemoryStudentRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public StudentRepositoryPort studentRepository() {
        return new InMemoryStudentRepository();
    }

    @Bean
    public StudentUseCase studentService(StudentRepositoryPort repository) {
        return new StudentService(repository);
    }
}
