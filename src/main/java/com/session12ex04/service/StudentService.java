package com.session12ex04.service;

import com.session12ex04.exception.StudentNotFoundException;
import com.session12ex04.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final List<Student> students = new ArrayList<>();
    private Long currentId = 1L;

    public StudentService() {
        students.add(new Student(currentId++, "SV001", "Nguyễn Văn A", "Java Web Service", 3.4));
        students.add(new Student(currentId++, "SV002", "Trần Thị B", "Frontend React", 3.7));
        students.add(new Student(currentId++, "SV003", "Lê Văn C", "Backend Spring Boot", 3.2));
    }

    public List<Student> getAllStudents() {
        logger.info("Fetching all students");
        return students;
    }

    public Student getStudentById(Long id) {
        logger.info("Finding student with id: {}", id);

        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("Student not found with id: {}", id);
                    return new StudentNotFoundException(id);
                });
    }

    public Student addStudent(Student student) {
        student.setId(currentId++);
        students.add(student);

        logger.info("Student created successfully with id: {}", student.getId());

        return student;
    }

    public Student updateStudent(Long id, Student newStudent) {
        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(newStudent.getStudentCode());
        existingStudent.setFullName(newStudent.getFullName());
        existingStudent.setMajor(newStudent.getMajor());
        existingStudent.setGpa(newStudent.getGpa());

        logger.info("Student updated successfully with id: {}", id);

        return existingStudent;
    }

    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        students.remove(existingStudent);

        logger.info("Student deleted successfully with id: {}", id);
    }
}
