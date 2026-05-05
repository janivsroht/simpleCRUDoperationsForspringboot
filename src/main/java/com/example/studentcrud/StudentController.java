package com.example.studentcrud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentcrud.repo.StudentRepository;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    @PatchMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedData) {
        // 1. Find the existing student from MySQL
        Student student = repository.findById(id).orElse(null);
        
        if (student != null) {
            // 2. Update only the fields provided
            if (updatedData.getFirstName() != null) student.setFirstName(updatedData.getFirstName());
            if (updatedData.getLastName() != null) student.setLastName(updatedData.getLastName());
            if (updatedData.getEmail() != null) student.setEmail(updatedData.getEmail());
            if (updatedData.getDateOfBirth() != null) student.setDateOfBirth(updatedData.getDateOfBirth());
            if (updatedData.getEnrollmentDate() != null) student.setEnrollmentDate(updatedData.getEnrollmentDate());
            if (updatedData.getCourse() != null) student.setCourse(updatedData.getCourse());
            if (updatedData.getGpa() != null) student.setGpa(updatedData.getGpa());
            // Add other fields as needed...

           
            return repository.save(student);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        repository.deleteById(id);
    }
}