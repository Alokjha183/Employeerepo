package com.alok.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alok.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
