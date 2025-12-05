package com.example.demo.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class StudentBean {
@Id
@GeneratedValue
private int rollno;
public StudentBean() {
	super();
	// TODO Auto-generated constructor stub
}
public StudentBean(int rollno, String name, String branch) {
	super();
	this.rollno = rollno;
	this.name = name;
	this.branch = branch;
}
private String name;
private String branch;
public int getRollno() {
	return rollno;
}
public void setRollno(int rollno) {
	this.rollno = rollno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getBranch() {
	return branch;
}
public void setBranch(String branch) {
	this.branch = branch;
}
@Override
public String toString() {
	return "\nStudentBean rollno=" + rollno + ", name=" + name + ", branch=" + branch;
}

}
