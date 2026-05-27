<%@ page import="java.util.*,com.sms.model.Student" %>

<%
List<Student> list =
(List<Student>) request.getAttribute("studentList");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Student</title>

<link rel="stylesheet" href="css/style.css">

<style>

table{
    width:100%;
    border-collapse:collapse;
}

th,td{
    border:1px solid black;
    padding:10px;
    text-align:center;
}

button{
    padding:5px 10px;
}

</style>

</head>

<body>

<h2 align="center">Student Records</h2>

<table>

<tr>

<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Course</th>
<th>Phone</th>
<th>Edit</th>
<th>Delete</th>

</tr>

<%
for(Student s : list){
%>

<tr>

<td><%= s.getId() %></td>
<td><%= s.getName() %></td>
<td><%= s.getEmail() %></td>
<td><%= s.getCourse() %></td>
<td><%= s.getPhone() %></td>

<td>

<a href="EditStudentServlet?id=<%= s.getId() %>">
<button>Edit</button>
</a>

</td>

<td>

<a href="DeleteStudentServlet?id=<%= s.getId() %>">
<button>Delete</button>
</a>

</td>

</tr>

<%
}
%>

</table>

</body>
</html>