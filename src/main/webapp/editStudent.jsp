<%@ page import="com.sms.model.Student" %>

<%
Student s = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

<div class="container">

    <h2>Edit Student</h2>

    <form action="EditStudentServlet" method="post">

        <!-- Hidden ID -->
        <input type="hidden"
               name="id"
               value="<%= s.getId() %>">

        <!-- Name -->
        <label>Name</label>

        <input type="text"
               name="name"
               value="<%= s.getName() %>"
               required>

        <!-- Email -->
        <label>Email</label>

        <input type="email"
               name="email"
               value="<%= s.getEmail() %>"
               required>

        <!-- Course -->
        <label>Course</label>

        <input type="text"
               name="course"
               value="<%= s.getCourse() %>"
               required>

        <!-- Phone -->
        <label>Phone</label>

        <input type="text"
               name="phone"
               value="<%= s.getPhone() %>"
               required>

        <!-- Button -->
        <button type="submit">
            UPDATE STUDENT
        </button>

    </form>

</div>

</body>
</html>