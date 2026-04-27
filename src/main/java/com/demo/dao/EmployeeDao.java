package com.demo.dao;

import com.demo.model.Employee;

public interface EmployeeDao {
	
	void addEmployee(Employee emp);
	
	void updateEmployee(Employee emp);
	
	void deleteEmployee(Employee emp);
	
	Employee getEmployeeById(int empid);  //fetching data 
	
	void startTransaction();
	
	void commitTransaction();
	
}
