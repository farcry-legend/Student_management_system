package com.deepak.sms.service;

import java.util.List;

import com.deepak.sms.dto.StudentDTO;
import com.deepak.sms.entity.Student;

public interface StudentService {

    StudentDTO saveStudent1(StudentDTO dto);

    Student getStudentById(Long id);

    List<Student> getAllStudents();

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);

    StudentDTO saveStudent(StudentDTO dto);

    Student saveStudent(Student student);

}
