package com.Spring_check1.SpringBoot_one.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Spring_check1.SpringBoot_one.Entity.Student;
import com.Spring_check1.SpringBoot_one.Repository.StuRepo;

@Service
public class StuService 
{

	@Autowired
	private StuRepo stuRepo;
	
	public Student addAllStudent(Student student)
	{
		return stuRepo.save(student);
	}
	
	public List<Student> getAllStudent()
	{
		return stuRepo.findAll();
	}
	public void deleteStudent(int id)
	{
		stuRepo.deleteById(id);
	}
}


