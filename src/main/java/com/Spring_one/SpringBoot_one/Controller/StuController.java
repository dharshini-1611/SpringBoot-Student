package com.Spring_one.SpringBoot_one.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Spring_one.SpringBoot_one.Entity.Student;
import com.Spring_one.SpringBoot_one.Service.StuService;

@RestController
@RequestMapping("/student")
public class StuController 
{
	  @Autowired
	  private StuService stuService;
	  
	  @PostMapping("/add")
	  public List<Student> addAllStudet(List<Student> student)
	  {
		  return stuService.addAllStudent(student);
	  }
	  @GetMapping
      public List<Student> getAllStudent()
      {
    	  return stuService.GetAllStudent();
      }
	  @DeleteMapping("/delete/{id}")
	  public String delete(@PathVariable int id)
	  {
		   stuService.delete(id);
		   return "DELETED";
	  }
	  
}
