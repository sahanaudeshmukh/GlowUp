<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

String path = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp Dashboard</title>

<style>

body{
    font-family:Arial,sans-serif;
    background:#fdf2f8;
    margin:0;
    padding:30px;
}

h1{
    text-align:center;
    color:#d63384;
}

.welcome{
    text-align:center;
    background:white;
    padding:20px;
    margin:20px auto;
    width:70%;
    border-radius:12px;
    box-shadow:0 0 10px lightgray;
}

.grid{
    display:grid;
    grid-template-columns:repeat(2,1fr);
    gap:20px;
    width:80%;
    margin:30px auto;
}

.card{
    background:white;
    border-radius:12px;
    box-shadow:0 0 8px lightgray;
    transition:0.3s;
    overflow:hidden;
}

.card:hover{
    transform:scale(1.03);
    background:#ffe6f2;
}

.card a{
    display:flex;
    flex-direction:column;
    justify-content:center;
    align-items:center;
    height:140px;
    width:100%;
    text-decoration:none;
    color:black;
    font-size:22px;
    font-weight:bold;
}

.logout{
    display:block;
    width:180px;
    margin:30px auto;
    padding:12px;
    background:#dc3545;
    color:white;
    text-align:center;
    border-radius:8px;
    text-decoration:none;
    font-weight:bold;
}

.logout:hover{
    background:#b02a37;
}

</style>

</head>

<body>

<h1>🌷 GlowUp Dashboard 🌷</h1>

<div class="welcome">

<h2>Welcome, <%= user.getFullName() %> 👋</h2>

<p><b>Email:</b> <%= user.getEmail() %></p>

<p><b>Phone:</b> <%= user.getPhone() %></p>

<p><b>Date of Birth:</b> <%= user.getDateOfBirth() %></p>

</div>

<div class="grid">

<div class="card">
<a href="<%=path%>/periodTracker.jsp">
🩸
<span>Period Tracker</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/bmi.jsp">
⚖
<span>BMI Calculator</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/waterTracker.jsp">
💧
<span>Water Tracker</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/moodTracker.jsp">
😊
<span>Mood Tracker</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/profile.jsp">
👧🏻
<span>My Profile</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/healthTips.jsp">
❤️
<span>Health Tips</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/diet.jsp">
🥗
<span>Diet Planner</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/exercise.jsp">
🧘
<span>Exercises</span>
</a>
</div>

<div class="card">
<a href="<%=path%>/reminder.jsp">
⏰
<span>Reminders</span>
</a>
</div>

</div>

<a class="logout" href="<%=path%>/LogoutServlet">🚪 Logout</a>

</body>
</html>