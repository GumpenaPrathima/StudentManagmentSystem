<%@ page import="com.sms.model.Employee" %>

<%

Employee employee =
(Employee) request.getAttribute("employee");

%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
</head>

<body>

<h2>Edit Employee</h2>

<form action="UpdateEmployeeServlet"
      method="post">

<input type="hidden"
       name="id"
       value="<%= employee.getId() %>">

Name:

<input type="text"
       name="name"
       value="<%= employee.getName() %>">

<br><br>

Department:

<input type="text"
       name="department"
       value="<%= employee.getDepartment() %>">

<br><br>

Email:

<input type="email"
       name="email"
       value="<%= employee.getEmail() %>">

<br><br>

Salary:

<input type="text"
       name="salary"
       value="<%= employee.getSalary() %>">

<br><br>

<input type="submit"
       value="Update Employee">

</form>

</body>
</html>