<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="container">

<h2>Add Employee</h2>

<form action="AddEmployeeServlet" method="post">

<input type="text"
       name="name"
       placeholder="Enter Name"
       required>

<input type="text"
       name="department"
       placeholder="Enter Department"
       required>

<input type="email"
       name="email"
       placeholder="Enter Email"
       required>

<input type="text"
       name="salary"
       placeholder="Enter Salary"
       required>

<button type="submit">SAVE EMPLOYEE</button>

</form>

</div>

</body>
</html>