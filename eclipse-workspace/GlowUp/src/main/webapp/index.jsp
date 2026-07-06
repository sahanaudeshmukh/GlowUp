<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Women's Health & Wellness Portal</title>

<style>

body{
    margin:0;
    font-family:Arial,sans-serif;
    background:linear-gradient(to right,#ffe6f2,#fff5f8);
}

.container{
    width:500px;
    margin:100px auto;
    background:white;
    padding:40px;
    text-align:center;
    border-radius:15px;
    box-shadow:0 0 15px lightgray;
}

h1{
    color:#d63384;
    margin-bottom:10px;
}

h3{
    color:#555;
    margin-bottom:30px;
}

p{
    color:#666;
    line-height:1.6;
}

.btn{
    display:inline-block;
    width:150px;
    padding:12px 0;
    background:#d63384;
    color:white;
    text-decoration:none;
    border-radius:8px;
    font-size:18px;
    font-weight:bold;
    text-align:center;
}

.btn:hover{
    background:#b02a6d;
}

.button-container{
    display:flex;
    justify-content:center;
    gap:20px;
    margin-top:25px;
}

</style>

</head>

<body>

<div class="container">

<h1>🌷 Welcome to GlowUp 🌷</h1>

<h3>Women's Health & Wellness Portal</h3>

<h3>Key Features</h3>

<ul style="text-align:left; display:inline-block; line-height:1.8; font-size:16px;">
    <li>🩸 Period Tracker & Prediction</li>
    <li>⚖️ BMI Calculator</li>
    <li>💧 Water Intake Tracker</li>
    <li>😊 Mood Tracker</li>
    <li>🥗 Diet Planner</li>
    <li>🧘 Exercise Planner</li>
    <li>❤️ Health Tips</li>
    <li>⏰ Reminder Management</li>
    <li>👧🏻 User Profile Management</li>
</ul>

<div class="button-container">
    <a href="login.jsp" class="btn">Login</a>
    <a href="register.jsp" class="btn">Register</a>
</div>

</div>

</body>
</html>