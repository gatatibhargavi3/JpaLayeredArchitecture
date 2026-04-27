package com.demo.dao;

import javax.persistence.EntityManager;

import com.demo.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	private EntityManager entity;
	
	public EmployeeDaoImpl() {                //to get entity object while this class loads it calls its this default constructor
		entity = JPAUtil.getEntityManager();
	}
	
	@Override
	public void addEmployee(Employee emp) {
		entity.persist(emp);
	}

	@Override
	public void updateEmployee(Employee emp) {
		entity.merge(emp);
	}

	@Override
	public void deleteEmployee(Employee emp) {
		entity.remove(emp);
	}

	@Override
	public Employee getEmployeeById(int empid) {
		Employee empdata = entity.find(Employee.class, empid);
		return empdata;
	}

	@Override
	public void startTransaction() {
		entity.getTransaction().begin();
	}

	@Override
	public void commitTransaction() {
		entity.getTransaction().commit();
	}

}
