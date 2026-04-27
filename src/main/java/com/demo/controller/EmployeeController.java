package com.demo.controller;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;

public class EmployeeController {
	public static void main(String[] args) {
		EmployeeService service= new EmployeeServiceImpl();
		
		Employee emp = new Employee(111, "keerthi", 8000, "kochi");
		
		service.addEmployee(emp);
	}
}

/*
Hibernate: create table Employer (empid integer not null, empadd varchar(255), empname varchar(255), empsal integer not null, primary key (empid)) engine=InnoDB
Hibernate: insert into Employer (empadd, empname, empsal, empid) values (?, ?, ?, ?)
*/