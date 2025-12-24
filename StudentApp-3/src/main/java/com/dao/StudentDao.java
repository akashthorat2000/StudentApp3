package com.dao;

import java.util.List;

import com.model.Student;

public interface StudentDao {

	public void insertStudent(Student student);
	public void updateStudent(Student student);
	public void deleteStudent(int id);
	public Student readByID(int id);
	public List<Student> getAllStudents();
}
