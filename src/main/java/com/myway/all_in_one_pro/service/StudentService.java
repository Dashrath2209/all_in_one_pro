package com.myway.all_in_one_pro.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myway.all_in_one_pro.model.Student;
import com.myway.all_in_one_pro.repo.StudentRepo;

@Service
public class StudentService {
@Autowired
private StudentRepo studentRepo;

public List<Student> getStudents() {
	return studentRepo.findAll();
}

public Student getStudentById(Integer id) {
	return studentRepo.findById(id).orElse(new Student());
}

public Student addStudent(Student student) {
	return studentRepo.save(student);
}

public Student updateStudent(Student student) {
	return studentRepo.save(student);
}

public void deleteStudent(Integer id) {
	studentRepo.deleteById(id);	
}

}
