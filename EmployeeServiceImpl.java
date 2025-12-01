package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService{
	EmployeeDao dao=new EmployeeDaoImpl();
	
	@Override
	public void addEmployee(Employee employee) {
		dao.save(employee);
		
	}

	@Override
	public List<Employee> getAllEmployee() {
		return dao.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		
		return dao.findById(id);
	}

	@Override
	public Employee updateEmployee(Employee employee) throws EmployeeNotFoundException {
		
		return dao.update(employee);
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException {
		dao.deleteById(id);
	}

}
