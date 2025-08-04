package com.emp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;import org.springframework.http.client.OkHttp3ClientHttpRequestFactory;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.emp.binding.EmployeeRequest;
import com.emp.binding.EmployeeResponse;
import com.emp.dao.Employee;
import com.emp.service.EmployeeService;

@RestController

public class EmployeeController {
private	EmployeeService employeeService;

public EmployeeController(EmployeeService employeeService) {
	this.employeeService = employeeService;
}

@PostMapping("/saveEmployeeData")
public ResponseEntity <EmployeeResponse> saveEmployeeData(EmployeeRequest employeeRequest) {
	EmployeeResponse saveEmployeeData = employeeService.saveEmployeeData(employeeRequest);
	return new ResponseEntity <EmployeeResponse>(saveEmployeeData,HttpStatus.ACCEPTED);
	
}
@GetMapping("/getEmployee")
public ResponseEntity<EmployeeResponse>  getEmployeeId(@RequestParam Integer employeeId) {
	EmployeeResponse employeeDataBasedOnId = employeeService. getEmployeeId((employeeId));
return new ResponseEntity<EmployeeResponse>(employeeDataBasedOnId,HttpStatusCode.valueOf(200));
}

 
@PutMapping("/UpdateEmployee")
public ResponseEntity<EmployeeResponse> updateEmployeeId(@RequestParam Integer employeeId, @RequestBody EmployeeRequest employeeRequest) {
    EmployeeResponse updateEmployeeId2 = employeeService.updateEmployeeId(employeeRequest, employeeId);
    return new ResponseEntity<EmployeeResponse>(updateEmployeeId2,HttpStatusCode.valueOf(201));
}

@GetMapping("/getEmployeeName")
public ResponseEntity<EmployeeResponse>  getByEmployeeName( @RequestParam String employeeName){
	EmployeeResponse employeeDataName = employeeService.getByEmployeeName(employeeName);
	   if (employeeDataName != null) {
	        return new ResponseEntity<>(employeeDataName, HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }
	}
	
@DeleteMapping("/deleteEmployee")
public ResponseEntity<String> deleteEmployeeId(@RequestParam Integer employeeId) {
    EmployeeResponse deleted = employeeService.deleteEmployeeId(employeeId);
    String msg;
    
    if (deleted != null) {
        msg = "Employee data deleted successfully for: " + deleted.getEmployeeName();
    } else {
        msg = "Employee ID not found";
    }

    return new ResponseEntity<>(msg, HttpStatus.ACCEPTED);
}
}

