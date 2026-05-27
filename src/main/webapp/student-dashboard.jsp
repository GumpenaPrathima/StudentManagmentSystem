<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#f2f2f2;
    margin:0;
    padding:0;
}

.navbar{
    background:#2c3e50;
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
    Student Dashboard
</div>

<!-- Main Container -->
<div class="container">

    <div class="card-container">

        <!-- My Profile -->
        <div class="card">

            <h2>My Profile</h2>

            <p>View student profile information</p>

            <a href="StudentProfileServlet">
                View Profile
            </a>

        </div>

        <!-- Attendance -->
        <div class="card">

            <h2>Attendance</h2>

            <p>Check attendance details</p>

            <a href="StudentAttendanceServlet">
                View Attendance
            </a>

        </div>

        <!-- Marks -->
        <div class="card">

            <h2>Marks</h2>

            <p>Check subject marks</p>

            <a href="StudentMarksServlet">
                View Marks
            </a>

        </div>

        <!-- Courses -->
        <div class="card">

            <h2>Courses</h2>

            <p>View enrolled courses</p>

            <a href="CoursesServlet">
                View Courses
            </a>

        </div>

        <!-- Timetable -->
        <div class="card">

            <h2>Timetable</h2>

            <p>Check class timetable</p>

            <a href="TimetableServlet">
                View Timetable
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