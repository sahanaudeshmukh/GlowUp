<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%@ page import="model.Water" %>
<%@ page import="dao.WaterDAO" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

WaterDAO dao = new WaterDAO();
Water latest = dao.getLatestWater(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Water Tracker</title>

<style>

body{
    font-family: Arial;
    background:#e6f7ff;
}

.container{
    width:500px;
    margin:40px auto;
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 0 10px gray;
}

h2{
    text-align:center;
    color:#0077b6;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
}

button{
    width:100%;
    padding:12px;
    background:#0077b6;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#005f8f;
}

.card{
    margin-top:20px;
    padding:20px;
    background:#d9f2ff;
    border-radius:10px;
}

a{
    text-decoration:none;
    color:#0077b6;
    font-weight:bold;
}

</style>

</head>

<body>

<div class="container">

<h2>💧 Water Intake Tracker</h2>

<form action="WaterServlet" method="post">

<label>Number of Glasses</label>

<input
type="number"
name="glasses"
min="1"
max="20"
required>

<button type="submit">
Save Water Intake
</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest Water Intake</h3>

<p><b>Date:</b> <%= latest.getIntakeDate() %></p>

<p><b>Glasses:</b> <%= latest.getGlasses() %></p>

<%
int remaining = 8 - latest.getGlasses();
if(remaining < 0){
    remaining = 0;
}
%>

<p><b>Daily Goal:</b> 8 Glasses</p>

<p><b>Remaining:</b> <%= remaining %> Glasses</p>

</div>

<%
}
%>

<br>

<center>

<a href="dashboard.jsp">
⬅ Back to Dashboard
</a>

</center>

</div>

</body>
</html>