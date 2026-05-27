<!DOCTYPE html>
<html>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="container">

<h2>Add Student</h2>

<form action="AddStudentServlet" method="post">

<input type="text"
       name="name"
       placeholder="Enter Name"
       required>

<input type="email"
       name="email"
       placeholder="Enter Email"
       required>

<input type="text"
       name="course"
       placeholder="Enter Course"
       required>

<input type="text"
       name="phone"
       placeholder="Enter Phone"
       required>

<button type="submit">SAVE STUDENT</button>

</form>

</div>

</body>
</html>