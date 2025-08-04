package com.emp.service;
import com.emp.binding.EmployeeRequest;
import com.emp.binding.EmployeeResponse;
import com.emp.dao.Employee;

public interface EmployeeService {
    
	 public  EmployeeResponse saveEmployeeData(EmployeeRequest employee);
	
	 public EmployeeResponse getEmployeeId(Integer employeeId);
	
	 public EmployeeResponse  updateEmployeeId(EmployeeRequest employeeRequest,Integer employeeId);

	 EmployeeResponse deleteEmployeeId(Integer employeeId);


	 
//	 public EmployeeResponse  getAllEmployeeDetails(EmployeeRequest employeeRequest);
	 
	 EmployeeResponse getByEmployeeName(String employeeName);

	
	 
}
