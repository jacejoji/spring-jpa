package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.bean.StudentBean;
import com.example.demo.dao.StudentDao;

@Service
public class StudentService {
	@Autowired
	private StudentDao dao;
	
	public Integer addStudent(StudentBean s) {
		if(s!=null) {
			dao.save(s);
			return 1;
		}else {
			return 0;
		}
	}
	public StudentBean getStudent(int id) {
		return dao.findById(id).get();
	}
	public int updateStudent(StudentBean s) {
		if(s!=null) {
			dao.save(s);
			return 1;
		}else {
			return 0;
		}
	}
	public int deleteStudent(int id) {
		if(dao.existsById(id)) {
			dao.deleteById(id);
			return 1;
		}else {
			return 0;
		}
	}
	public List<StudentBean> showStudent() {
		return dao.findAll();
	}
	public StudentBean findStudent(int rollno) {
		return dao.findByStudentId(rollno);
	}
	public List<StudentBean> findRollByStudent(int rollno)
	{
		Optional<StudentBean> s=dao.findById(1);
		StudentBean s1=s.orElse(new StudentBean());
		return dao.findByRollno(rollno);
	}
	
		

}
