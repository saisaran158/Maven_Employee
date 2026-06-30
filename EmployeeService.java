package com.kce.employee.service;

import java.util.List;

import com.kce.employee.dao.EmployeeDAO;
import com.kce.employee.entity.Employee;

public class EmployeeService {

	public EmployeeDAO employeeDAO;

	public String insert(Employee emp) {
		employeeDAO=new EmployeeDAO();
		if (emp.getName() != null && emp.getDept() != null && 
				emp.getDesignation() != null && emp.getSalary()>=0) {
			employeeDAO.insert(emp);
			return "Success";
		}
		return "Failed";

	}

	public String update(Employee emp,int empID) {
		employeeDAO=new EmployeeDAO();
		if (emp.getName() != null && emp.getDept() != null && 
				emp.getDesignation() != null && emp.getSalary()>=0) {
			employeeDAO.update(emp,empID);
			return "Success";
		}
		return "Failed";
	}

	public void delete(int empID) {
		employeeDAO=new EmployeeDAO();
		employeeDAO.delete(empID);
	}

	public Employee fetchbyId(int empID) {
		employeeDAO=new EmployeeDAO();
		return employeeDAO.fetchbyId(empID);
	}

	public List<Employee> fetchAll() {
		employeeDAO=new EmployeeDAO();
		return employeeDAO.fetchAll();
	}
}
