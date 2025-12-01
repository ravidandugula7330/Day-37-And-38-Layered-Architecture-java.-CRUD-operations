package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;

public interface EmployeeDao {
	
	//save or creat employee
	public void save(Employee employee);
	//show all employees
	public List<Employee>findAll();
	//search the employee by id
	public Employee findById(int id)throws EmployeeNotFoundException;
	//update the employee through id
	public Employee update(Employee employee)throws EmployeeNotFoundException;
	//delete the employee using id
	public void deleteById(int id) throws EmployeeNotFoundException;
}
