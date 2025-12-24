package com.service;

import java.util.List;

import com.model.Student;

public interface StudentService {

	public void addStudent(Student student);
	public void modifyStudent(Student student);
	public void removeStudent(int id);
	public Student fetchByStudent(int id);
	public List<Student> retrieveAllStudents();
}
