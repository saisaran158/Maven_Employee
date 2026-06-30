package com.kce.employee.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.kce.employee.entity.Employee;
import com.kce.employee.util.HibernateUtil;

public class EmployeeDAO {

	private SessionFactory sessionFactory = HibernateUtil.getSession();
	private Session session = sessionFactory.openSession();

	public void insert(Employee emp) {
		session.getTransaction().begin();
		session.persist(emp);
		session.getTransaction().commit();
	}

	public void update(Employee emp,int empID) {
		session.getTransaction().begin();
		Employee _employee = session.get(Employee.class, empID);
		_employee.setName(emp.getName());
		_employee.setDept(emp.getDept());
		_employee.setDesignation(emp.getDesignation());
		_employee.setSalary(emp.getSalary());
		session.merge(_employee);
		session.getTransaction().commit();
	}

	public void delete(int empID) {
		session.getTransaction().begin();
		Employee _employee = session.get(Employee.class, empID);
		session.remove(_employee);
		session.getTransaction().commit();
	}
	
	public Employee fetchbyId(int empID) {
		session.getTransaction().begin();
		Employee _employee = session.get(Employee.class, empID);
		return _employee;
	}
	
	public List<Employee> fetchAll(){
		session.getTransaction().begin();
		List<Employee> lists=session.createQuery("from Employee").list();
		return lists;
	}

}
