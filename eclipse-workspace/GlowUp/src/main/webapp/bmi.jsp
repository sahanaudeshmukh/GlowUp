<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%@ page import="model.BMI" %>
<%@ page import="dao.BMIDAO" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

BMIDAO dao = new BMIDAO();
BMI latest = dao.getLatestBMI(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - BMI Calculator</title>

<style>

body{
    font-family: Arial;
    background:#fff0f5;
}

.container{
    width:500px;
    margin:40px auto;
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0px 0px 10px gray;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
}

button{
    width:100%;
    padding:12px;
    background:#d63384;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background:#b0266d;
}

.card{
    margin-top:20px;
    padding:20px;
    background:#ffe6f2;
    border-radius:10px;
}

</style>

</head>

<body>

<div class="container">

<h2 align="center">⚖ BMI Calculator</h2>

<form action="BMIServlet" method="post">

<label>Height (cm)</label>

<input type="number"
       name="height"
       step="0.1"
       required>

<label>Weight (kg)</label>

<input type="number"
       name="weight"
       step="0.1"
       required>

<button type="submit">
Calculate BMI
</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest BMI</h3>

<p><b>Height:</b> <%= latest.getHeight() %> cm</p>

<p><b>Weight:</b> <%= latest.getWeight() %> kg</p>

<p><b>BMI:</b> <%= latest.getBmi() %></p>

<p><b>Status:</b> <%= latest.getBmiStatus() %></p>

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