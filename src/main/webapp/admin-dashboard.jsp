<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>

body{
    font-family: Arial;
    background:#f2f2f2;
    margin:0;
    padding:0;
}

.navbar{
    background:#1e1e2f;
    color:white;
    padding:15px;
    text-align:center;
    font-size:24px;
}

.container{
    width:80%;
    margin:40px auto;
}

.card{
    background:white;
    padding:25px;
    margin:20px;
    border-radius:10px;
    box-shadow:0px 0px 10px #ccc;
    text-align:center;
}

a{
    display:inline-block;
    margin-top:15px;
    padding:12px 20px;
    background:blue;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

.row{
    display:flex;
    justify-content:space-around;
    flex-wrap:wrap;
}

</style>

</head>

<body>

<div class="navbar">

Admin Dashboard

</div>

<div class="container">

<div class="row">

<!-- Student Management -->

<div class="card">

<h2>Student Management</h2>

<p>Add, View, Edit and Delete Students</p>

<a href="addStudent.jsp">

Add Student

</a>

<br><br>

<a href="ViewStudentsServlet">

View Students

</a>

</div>

<!-- Employee Management -->

<div class="card">

<h2>Employee Management</h2>

<p>Add, View, Edit and Delete Employees</p>

<a href="addEmployee.jsp">

Add Employee

</a>

<br><br>

<a href="ViewEmployeeServlet">

View Employees

</a>

</div>

</div>

<br><br>

<center>

<a href="LogoutServlet">

Logout

</a>

</center>

</div>

</body>
</html>