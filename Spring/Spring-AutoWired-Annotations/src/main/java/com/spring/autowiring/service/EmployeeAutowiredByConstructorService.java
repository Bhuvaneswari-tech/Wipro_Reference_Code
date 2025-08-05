package com.spring.autowiring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.spring.autowiring.model.Employee;

public class EmployeeAutowiredByConstructorService {
	@Autowired
	private Employee employee;
	
	//public EmployeeAutowiredByConstructorService() {}

	//Autowired annotation on Constructor is equivalent to autowire="constructor"
	
	/*public EmployeeAutowiredByConstructorService(int id,String name) {
		this.id=id;
	}*/
	
	@Autowired
	public EmployeeAutowiredByConstructorService(@Qualifier("employee") Employee emp){
		this.employee=emp;
	}
	
	public Employee getEmployee() {
		return this.employee;
	}
}
