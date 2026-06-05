package com.Spring_one.SpringBoot_one.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Spring_one.SpringBoot_one.Entity.Student;

public interface StuRepo extends JpaRepository<Student, Integer>{

}
