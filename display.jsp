<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.kce.employee.entity.Employee"%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
	Employee res = (Employee) request.getAttribute("emps");
	if (res == null) {
	%>
	<p>No Matching record exists! Please try again!</p>
	<%
	} else {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>Emp ID</th>
				<th>Name</th>
				<th>Department</th>
				<th>Designation</th>
				<th>Salary</th>
			</tr>
		</thead>
		<tbody>
			
			<tr>
				<td><%=res.getEmpId()%></td>
				<td><%=res.getName()%></td>
				<td><%=res.getDept()%></td>
				<td><%=res.getDesignation()%></td>
				<td><%=res.getSalary()%></td>
			</tr>
		</tbody>
	</table>
	<%
	}
	%>
</body>
</html>