package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.bean.StudentBean;

@Repository
public interface StudentDao extends JpaRepository<StudentBean, Integer> {
	
	@Query(value = "select s from StudentBean s where s.rollno=:rollno",nativeQuery = true)
	public StudentBean findByStudentId(@Param("rollno")int rollno);
	
	@Query(value = "select s from StudentBean s where  s.rollno>?2 and s.branch=?1",nativeQuery = true)
	public List<StudentBean> findByBranch(String branch,int id);
	
	public List<StudentBean> findByBranch(String name);
	//findbyrollno
	public List<StudentBean> findByRollno(int rollno);
}
