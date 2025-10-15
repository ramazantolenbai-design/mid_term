package com.example.practice2.Service;

import com.example.practice2.Book.Students;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentsService {
    List<Long> getAll();

    void addStudent(Students students);

    void updateStudent(Long id, Students students);

    boolean deleteStudent(Long id);
}
