<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.kce.employee.entity.Employee"%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	List<Employee> arr = (List<Employee>) request.getAttribute("lists");
	if (arr == null) {
	%>
	<p>No records exists!</p>
	<%
	} else {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>EmpID</th>
				<th>Name</th>
				<th>Department</th>
				<th>Designation</th>
				<th>Salary</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (Employee item : arr) {
			%>
			<tr>
				<td><%=item.getEmpId()%></td>
				<td><%=item.getName()%></td>
				<td><%=item.getDept()%></td>
				<td><%=item.getDesignation()%></td>
				<td><%=item.getSalary()%></td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>