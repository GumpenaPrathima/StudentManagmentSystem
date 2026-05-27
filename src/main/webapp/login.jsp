<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="container">

<h2>Admin Login</h2>

<form action="LoginServlet" method="post">

<input type="text"
       name="username"
       placeholder="Enter Username"
       required>

<input type="password"
       name="password"
       placeholder="Enter Password"
       required>

<button type="submit">LOGIN</button>

</form>

</div>

</body>
</html>