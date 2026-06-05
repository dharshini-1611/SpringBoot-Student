package com.Spring_check1.SpringBoot_one.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Spring_check1.SpringBoot_one.Entity.Student;

public interface StuRepo extends JpaRepository<Student, Integer>{

}
