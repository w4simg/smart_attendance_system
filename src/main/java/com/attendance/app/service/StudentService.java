package com.attendance.app.service;

import com.attendance.app.model.Student;
import com.attendance.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public void deleteStudentById(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchStudents(String name) {
        if (name != null && !name.isEmpty()) {
            return studentRepository.findByNameContainingIgnoreCase(name);
        }
        return studentRepository.findAll();
    }
    
    public long getCount() {
        return studentRepository.count();
    }
}
