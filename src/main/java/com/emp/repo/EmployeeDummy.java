package com.emp.repo;

import org.springframework.data.repository.CrudRepository;

import com.emp.binding.EmployeeResponse;
import com.emp.dao.Employee;

public interface EmployeeDummy extends CrudRepository<Employee, Integer>{

	//Custom Query Because is the Name is the Not primary key
	
	public Employee findByEmployeeName(String employeeName);
//	EmployeeResponse getEmployeeDataName(String employeeName);
	
	
//	 EmployeeResponse getEmployeeDataName(String employeeName);
}