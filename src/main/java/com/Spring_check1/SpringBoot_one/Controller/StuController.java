package com.Spring_check1.SpringBoot_one.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Spring_check1.SpringBoot_one.Entity.Student;
import com.Spring_check1.SpringBoot_one.Service.StuService;

@RestController
@RequestMapping("/student")
public class StuController
{
	
	@Autowired
	private StuService stuService;
	
//	@PostMapping("/add")
//	public Student addAllStudent(@RequestBody Student student)
//	{
//		return stuService.addAllStudent(student);
//	}
//	
     
     @GetMapping("/add")
     public Student insertStudent()
     {
    	 Student s=new Student();
    	 s.setCourse("Java");
    	 s.setName("dharshu");
    	 s.setCourse("Python");
    	 s.setName("subha");
    	 return stuService.addAllStudent(s);
     }
     @GetMapping("/all")
     public List<Student> getAllStudent()
     {
        return stuService.getAllStudent();
     }
     
     @DeleteMapping("/delete/{id}")
     public String deleteStudent(@PathVariable int id)
     {
    	 stuService.deleteStudent(id);
    	 return "DELETED";
     }
}
