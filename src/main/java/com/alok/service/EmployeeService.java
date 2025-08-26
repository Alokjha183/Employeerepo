package com.alok.service;

import java.util.List;
import java.util.Optional;

import com.alok.entity.Employee;

public interface EmployeeService {

	Employee saveEmployee(Employee employee);

	List<Employee> getAllEmployees();

	Optional<Employee> getEmployeeById(Long id);

	Employee updateEmployee(Long id, Employee employeeDetails);

	void deleteEmployee(Long id);

}
