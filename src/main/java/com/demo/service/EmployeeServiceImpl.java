package com.demo.service;

import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;
import com.demo.model.Employee;

public class EmployeeServiceImpl implements EmployeeService{
	private EmployeeDao dao;                                      //needs dao object (data)

	public EmployeeServiceImpl() {
		dao = new EmployeeDaoImpl(); // initilized dao layer
	}
	
	@Override
	public void addEmployee(Employee emp) {
		dao.startTransaction();
		dao.addEmployee(emp);
		dao.commitTransaction();
	}

	@Override
	public void updateEmployee(Employee emp) {
		dao.startTransaction();
        dao.updateEmployee(emp);
        dao.commitTransaction();
	}

	@Override
	public void deleteEmployee(Employee emp) {
		dao.startTransaction();
        dao.deleteEmployee(emp);
        dao.commitTransaction();
	}

	@Override
	public Employee findEmployeeById(int empid) {
		Employee fetched=dao.getEmployeeById(empid);
		return fetched;
	}

}
