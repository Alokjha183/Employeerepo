package com.alok.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alok.entity.Employee;
import com.alok.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService {
     @Autowired
	 EmployeeRepository repo;

	@Override
	public Employee saveEmployee(Employee employee) {
		
		return repo.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Optional<Employee> getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id);
	}

	@Override
	public Employee updateEmployee(Long id, Employee employeeDetails) {
		 Employee employee = repo.findById(id).orElseThrow(()-> new RuntimeException("Employee not found with id" +id));
		     employee.setName(employeeDetails.getName());
		     employee.setDepartment(employeeDetails.getDepartment());
		     employee.setSalary(employeeDetails.getSalary());
		
		return repo.save(employee);
	}

	@Override
	public void deleteEmployee(Long id) {
		repo.deleteById(id);

	}

}
