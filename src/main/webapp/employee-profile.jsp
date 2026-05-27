<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Profile</title>

<style>

body{
    font-family:Arial;
    background:#f2f2f2;
}

.container{
    width:500px;
    margin:50px auto;
    background:white;
    padding:30px;
    border-radius:10px;
}

h2{
    text-align:center;
}

p{
    font-size:18px;
}

a{
    padding:10px 15px;
    background:green;
    color:white;
    text-decoration:none;
}

</style>

</head>
<body>

<div class="container">

<h2>Employee Profile</h2>

<p><b>ID:</b> ${id}</p>

<p><b>Name:</b> ${name}</p>

<p><b>Department:</b> ${department}</p>

<p><b>Email:</b> ${email}</p>

<br>

<a href="employee-dashboard.jsp">Back</a>

</div>

</body>
</html>