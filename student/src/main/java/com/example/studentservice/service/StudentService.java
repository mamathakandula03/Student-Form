package com.example.studentservice.service;

import com.example.studentservice.entity.Student;
import com.example.studentservice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // SAVE
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // GET BY ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));
    }

    // DELETE
    public String deleteStudent(Long id) {

        repository.deleteById(id);

        return "Student Deleted Successfully";
    }

    // UPDATE
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));

        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setFatherName(student.getFatherName());
        existingStudent.setMotherName(student.getMotherName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDob(student.getDob());
        existingStudent.setGender(student.getGender());
        existingStudent.setBloodGroup(student.getBloodGroup());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setAddress(student.getAddress());

        return repository.save(existingStudent);
    }
}