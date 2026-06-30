package com.kce.employee.servlets;

import java.io.IOException;
import java.util.List;

import com.kce.employee.entity.Employee;
import com.kce.employee.service.EmployeeService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

	EmployeeService empSer;

	public String insert(HttpServletRequest request) {
		Employee emp = new Employee();
		emp.setName(request.getParameter("name"));
		emp.setDept(request.getParameter("dept"));
		emp.setDesignation(request.getParameter("dsgn"));
		emp.setSalary(Float.parseFloat(request.getParameter("salary")));
		empSer = new EmployeeService();
		return empSer.insert(emp);
	}

	public String update(HttpServletRequest request) {
		Employee emp = new Employee();
		emp.setName(request.getParameter("name"));
		emp.setDept(request.getParameter("dept"));
		emp.setDesignation(request.getParameter("dsgn"));
		emp.setSalary(Float.parseFloat(request.getParameter("salary")));
		int empID = Integer.parseInt(request.getParameter("id"));
		empSer = new EmployeeService();
		return empSer.update(emp, empID);
	}

	public void delete(HttpServletRequest request) {
		int empID = Integer.parseInt(request.getParameter("id"));
		empSer = new EmployeeService();
		empSer.delete(empID);
	}

	public Employee fetchbyID(HttpServletRequest request) {
		int empID = Integer.parseInt(request.getParameter("id"));
		empSer = new EmployeeService();
		return empSer.fetchbyId(empID);
	}
	
	public List<Employee> fetchAll() {
		empSer = new EmployeeService();
		return empSer.fetchAll(); 
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		if (action.equals("save")) {
			String res = insert(request);
			if(res.equals("Success")) {
				RequestDispatcher rd1=request.getRequestDispatcher("/success.html");
				rd1.forward(request, response);
			}
			else {
				RequestDispatcher rd2=request.getRequestDispatcher("/error.html");
				rd2.forward(request, response);
			}
		}
		else if (action.equals("update")) {
			String res = update(request);
			if(res.equals("Success")) {
				RequestDispatcher rd3=request.getRequestDispatcher("/update.html");
				rd3.forward(request, response);
			}
			else {
				RequestDispatcher rd4=request.getRequestDispatcher("/error.html");
				rd4.forward(request, response);
			}
		}
		else if (action.equals("delete")) {
			delete(request);
			RequestDispatcher rd5=request.getRequestDispatcher("/delete.html");
			rd5.forward(request, response);
		}
		else if(action.equals("fetch")) {
			Employee emp=fetchbyID(request);
			request.setAttribute("emps",emp);
			RequestDispatcher rd6=request.getRequestDispatcher("/display.jsp");
			rd6.forward(request, response);
		}
		else if(action.equals("fetchAll")) {
			List<Employee>lists = fetchAll();
			request.setAttribute("lists",lists);
			RequestDispatcher rd7=request.getRequestDispatcher("/displayAll.jsp");
			rd7.forward(request, response);
		}
		else if(action.equals("showUpdate")) {
		    List<Employee> lists = fetchAll();
		    request.setAttribute("lists", lists);
		    RequestDispatcher rd =
		            request.getRequestDispatcher("/updating.jsp");
		    rd.forward(request, response);
		}
		else if(action.equals("showDelete")) {
		    List<Employee> lists = fetchAll();
		    request.setAttribute("lists", lists);
		    RequestDispatcher rd =
		            request.getRequestDispatcher("/deleting.jsp");
		    rd.forward(request, response);
		}

		else if(action.equals("showFetch")) {
		    List<Employee> lists = fetchAll();
		    request.setAttribute("lists", lists);
		    RequestDispatcher rd =
		            request.getRequestDispatcher("/fetching.jsp");
		    rd.forward(request, response);
		}

	}

}
