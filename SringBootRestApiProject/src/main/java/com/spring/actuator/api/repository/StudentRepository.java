package com.spring.actuator.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.actuator.api.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}
