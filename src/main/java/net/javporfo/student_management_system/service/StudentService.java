package net.javporfo.student_management_system.service;

import java.util.List;

import net.javporfo.student_management_system.dto.StudentDto;

public interface StudentService {
    List<StudentDto> getAllStudents();

    void addStudent(StudentDto student);

    StudentDto getStudentById(Long studentId);

    void updateStudent(StudentDto studentDto);

    void deleteStudent(Long studentId);
}
