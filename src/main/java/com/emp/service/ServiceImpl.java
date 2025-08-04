package com.emp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.emp.binding.EmployeeRequest;
import com.emp.binding.EmployeeResponse;
import com.emp.dao.Employee;
import com.emp.repo.EmployeeDummy;

import ch.qos.logback.core.joran.util.beans.BeanUtil;

@Service
public class ServiceImpl implements EmployeeService {

	private EmployeeDummy employeeDummy;

	public ServiceImpl(EmployeeDummy employeeDummy) {
		this.employeeDummy = employeeDummy;
	}

	@Override
	public EmployeeResponse saveEmployeeData(EmployeeRequest employeeRequest) {
		Employee e = new Employee();
		BeanUtils.copyProperties(employeeRequest, e);
		
		EmployeeResponse er = new EmployeeResponse();
		
		Employee result = employeeDummy.save(e);
		BeanUtils.copyProperties(result, er);
		return er;
	}


	@Override
	public EmployeeResponse getEmployeeId(Integer employeeId) {
		Optional<Employee> byId = employeeDummy.findById(employeeId);

		if (byId.isPresent()) {
			Employee employee = byId.get();
			EmployeeResponse response = new EmployeeResponse();
			BeanUtils.copyProperties(employee, response);
			return response;
		}else {
	}
		return null;
	}

	@Override
	public EmployeeResponse updateEmployeeId(EmployeeRequest employeeRequest, Integer employeeId) {
		Optional<Employee> byId = employeeDummy.findById(employeeId);

		if (byId.isPresent()) {

			Employee employee2 = byId.get();
			if (employeeRequest.getEmployeeName() != null && !(employeeRequest.getEmployeeName().isEmpty())) {
				employee2.setEmployeeName(employeeRequest.getEmployeeName());
			}

			if (employeeRequest.getEmployeeAddress() != null && !(employeeRequest.getEmployeeAddress().isEmpty())) {
				employee2.setEmployeeAddress(employeeRequest.getEmployeeAddress());
			}

			if (employeeRequest.getEmployeeSalary() != null) {
				employee2.setEmployeeSalary(employeeRequest.getEmployeeSalary());
			}

			if (employeeRequest.getEmployeeJob() != null && !(employeeRequest.getEmployeeJob().isEmpty())) {
				employee2.setEmployeeJob(employeeRequest.getEmployeeJob());
			}

			employeeDummy.save(employee2);

			EmployeeResponse response = new EmployeeResponse();
			BeanUtils.copyProperties(employee2, response);
			return response;
		}else {

		return null;
	}
	}

	public EmployeeResponse deleteEmployeeId(Integer employeeId) {
		Optional<Employee> byId = employeeDummy.findById(employeeId);

		if (byId.isPresent()) {
			Employee employee2 = byId.get(); // 👈 capture employee before deletion
			employeeDummy.deleteById(employeeId);

			EmployeeResponse response = new EmployeeResponse();
			BeanUtils.copyProperties(employee2, response);
			return response;
		}else {

		return  null; // or throw exception
	}
	}

	@Override
	public EmployeeResponse getByEmployeeName(String employeeName) {
		Employee byEmployeeName = employeeDummy.findByEmployeeName(employeeName);
		System.out.println("===================================== "+byEmployeeName);
		if(byEmployeeName !=null) {
			  EmployeeResponse response = new EmployeeResponse();
		        BeanUtils.copyProperties(byEmployeeName, response);
		        return response;
		    }else {
		    return null;
	}
}
}



