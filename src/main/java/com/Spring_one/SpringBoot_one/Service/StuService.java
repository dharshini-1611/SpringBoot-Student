package com.Spring_one.SpringBoot_one.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Spring_one.SpringBoot_one.Entity.Student;
import com.Spring_one.SpringBoot_one.Repository.StuRepo;


@Service
public class StuService 
{
	@Autowired
	private StuRepo stuRepo;
	//post
	public List<Student> addAllStudent(List<Student> student)
	{
		return stuRepo.saveAll(student);
	}
	//get
	public List<Student> GetAllStudent()
	{
		return stuRepo.findAll();
	}
	//delete
	public void delete(int id)
	{
		stuRepo.deleteById(id);
	}

}
