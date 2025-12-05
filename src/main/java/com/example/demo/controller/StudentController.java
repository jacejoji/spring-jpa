package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bean.StudentBean;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/")
public class StudentController {
	@Autowired
	private StudentService service;
	@PostMapping("/redirect")
	public String redirect(@RequestParam("username") String username, @RequestParam("password") String pass) {
	    if ("admin".equals(username) && "password".equals(pass)) {
	        return "redirect:/userdata?username=" + username + "&password=" + pass;
	    }
	    return "redirect:/userdata?username=invalid&password=invalid";
	}
	@GetMapping("/userdata")
	@ResponseBody
	public String userdata(@RequestParam("username") String name,@RequestParam("password") String pass) {
		String ret="Invalid";
		if(name.equals("admin")&&pass.equals("password")) {
			ret="Valid";
		}
		return ret;
	}
	@PostMapping("/addstudent")
	public String insert(@RequestBody StudentBean s) {
		return "<center><h1>"+service.addStudent(s)+"Student Added</h1></center>";
	}
	@PutMapping("/updatestudent")
	public ResponseEntity<String> update(@RequestBody StudentBean s) {
		return ResponseEntity.ok().body("<center><h1>"+service.updateStudent(s)+"Student Updated</h1></center>");
	}
	@GetMapping("/getstudent")
	public ResponseEntity<StudentBean> get(@RequestBody StudentBean s) {
		return ResponseEntity.ok().body(service.getStudent(s.getRollno()));
	}
	@DeleteMapping("/deletestudent/{rollno}")
	public String delete(@PathVariable int rollno) {
		return "<center><h1>"+service.deleteStudent(rollno)+"Student Deleted</h1></center>";
	}
	@GetMapping("/showstudent")
	public List<StudentBean> show() {
		return service.showStudent();
	}
}
