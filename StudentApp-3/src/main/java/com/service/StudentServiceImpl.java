package com.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.StudentDao;
import com.model.Student;

@Service
public class StudentServiceImpl implements StudentService{
	
	private StudentDao studentdao;

	@Override
	public void addStudent(Student student) {
		studentdao.insertStudent(student);
		
	}
	
	public StudentDao getStudentDao() {
		return studentdao;
	}

	@Autowired
	public void setStudentDao(StudentDao studentdao) {
		this.studentdao = studentdao;
	}

	@Override
	public void modifyStudent(Student student) {
		
		studentdao.updateStudent(student);
		
	}

	@Override
	public void removeStudent(int id) {
		studentdao.deleteStudent(id);
		
	}

	@Override
	public Student fetchByStudent(int id) {
		 return studentdao.readByID(id);
	}

	@Override
	public List<Student> retrieveAllStudents() {
		
		return studentdao.getAllStudents();
	}

}
