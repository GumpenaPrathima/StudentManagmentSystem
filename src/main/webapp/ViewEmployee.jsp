<%@ page import="java.util.*" %>
<%@ page import="com.sms.model.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Employee</title>
</head>

<body>

<h2>Employees List</h2>

<table border="1">

<tr>

<th>ID</th>
<th>Name</th>
<th>Department</th>
<th>Email</th>
<th>Salary</th>
<th>Edit</th>
<th>Delete</th>

</tr>

<%

List<Employee> list =
(List<Employee>) request.getAttribute("employees");

if(list != null){

for(Employee e : list) {

%>

<tr>

<td><%= e.getId() %></td>
<td><%= e.getName() %></td>
<td><%= e.getDepartment() %></td>
<td><%= e.getEmail() %></td>
<td><%= e.getSalary() %></td>

<td>

<a href="EditEmployeeServlet?id=<%= e.getId() %>">

Edit

</a>

</td>

<td>

<a href="DeleteEmployeeServlet?id=<%= e.getId() %>">

Delete

</a>

</td>

</tr>

<%
}
}
%>

</table>

</body>
</html>