<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Dashboard</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#f2f2f2;
    margin:0;
    padding:0;
}

.navbar{
    background:#34495e;
    color:white;
    padding:15px;
    text-align:center;
    font-size:28px;
    font-weight:bold;
}

.container{
    width:90%;
    margin:30px auto;
}

.card-container{
    display:flex;
    flex-wrap:wrap;
    gap:20px;
    justify-content:center;
}

.card{
    width:250px;
    background:white;
    padding:25px;
    border-radius:10px;
    text-align:center;
    box-shadow:0px 0px 10px #ccc;
    transition:0.3s;
}

.card:hover{
    transform:scale(1.03);
}

.card h2{
    color:#2c3e50;
}

.card p{
    color:#555;
}

.card a{
    display:inline-block;
    margin-top:15px;
    padding:10px 15px;
    background:green;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

.card a:hover{
    background:darkgreen;
}

</style>

</head>

<body>

<!-- Navbar -->
<div class="navbar">
    Employee Dashboard
</div>

<!-- Main Container -->
<div class="container">

    <div class="card-container">

        <!-- My Profile -->
        <div class="card">

            <h2>My Profile</h2>

            <p>View employee information</p>

            <a href="EmployeeProfileServlet">
                View Profile
            </a>

        </div>

        <!-- Manage Students -->
        <div class="card">

            <h2>Manage Students</h2>

            <p>Add, edit and manage students</p>

            <a href="ViewStudentsServlet">
                Manage Students
            </a>

        </div>

        <!-- Salary -->
        <div class="card">

            <h2>Salary Details</h2>

            <p>Check salary information</p>

            <a href="SalaryServlet">
                View Salary
            </a>

        </div>

        <!-- Attendance -->
        <div class="card">

            <h2>Attendance</h2>

            <p>Manage student attendance</p>

            <a href="AttendanceServlet">
                Attendance
            </a>

        </div>

        <!-- Marks -->
        <div class="card">

            <h2>Marks</h2>

            <p>Update student marks</p>

            <a href="MarksServlet">
                Manage Marks
            </a>

        </div>

        <!-- Logout -->
        <div class="card">

            <h2>Logout</h2>

            <p>Exit dashboard safely</p>

            <a href="index.jsp">
                Logout
            </a>

        </div>

    </div>

</div>

</body>
</html>