package com.codegnan.controller;

import java.util.List;

import com.codegnan.exceptions.EmployeeNotFoundException;
import com.codegnan.model.Employee;
import com.codegnan.service.EmployeeService;
import com.codegnan.service.EmployeeServiceImpl;

public class EmployeeController {

	public static void main(String[] args) {
		EmployeeService service=new EmployeeServiceImpl();
		//add employrees
		service.addEmployee(new Employee(1,"ravi",50000));
		service.addEmployee(new Employee(2,"sai",60000));
		service.addEmployee(new Employee(3,"harshi",70000));
		service.addEmployee(new Employee(4,"sathish",750000));
		service.addEmployee(new Employee(5,"aravind",80000));
		System.out.println("Employee added sucessfully");
		
		System.out.println("All employees");
		System.out.println("------------------------");
		List<Employee>employees=service.getAllEmployee();
		for(Employee emp:employees) {
			System.out.println(emp);
		}
		//get employee by id 2
		System.out.println("Fetching employee with ID:2");
		try {
			Employee fetchEmployee=service.getEmployeeById(2);
			System.out.println(fetchEmployee);
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//update the employee with id 3
		System.out.println("update the employee with id 3");
		try {
			Employee updated=service.updateEmployee(new Employee(3,"suresh",2700));
			System.out.println("updated Employee :" +updated);
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//delete employee with id 1
		try {
			service.deleteEmployee(1);
			System.out.println("Employee deleted Successfully");
		} catch (EmployeeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("After all modifications employee list");
		System.out.println("All employees");
		System.out.println("------------------------");
		List<Employee>employee=service.getAllEmployee();
		for(Employee emp:employee) {
			System.out.println(emp);
		}
	}

}
