package com.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mapper.StudentRowMapper;
import com.model.Student;

@Repository
public class StudentdaoImpl implements StudentDao{
	
	@Autowired
	JdbcTemplate jdbctemplate;
	
	
	@Override
	public void insertStudent(Student student) {
		String sql = "INSERT INTO STUDENT (id,name,marks) values (?,?,?)";
		
		jdbctemplate.update(sql,student.getId(),student.getName(),student.getMarks());
		
	}

	@Override
	public void updateStudent(Student student) {
		String sql= "update student set name=?, marks=? where id=?";
		jdbctemplate.update(sql, student.getName(),student.getMarks(),student.getId());
		
	}

	@Override
	public void deleteStudent(int id) {
		String sql= "delete from student where id=?";
		jdbctemplate.update(sql,id);
	}

	@Override
	public Student readByID(int id) {
		 String sql = "SELECT * FROM student WHERE id=?";
		return jdbctemplate.queryForObject(sql, new StudentRowMapper(),id);
	       
		 
	}

	@Override
	public List<Student> getAllStudents() {
		String sql= "select * from student";
		return jdbctemplate.query(sql, new StudentRowMapper());
		 
	}

}
