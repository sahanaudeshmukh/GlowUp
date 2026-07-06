<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User"%>
<%@ page import="model.Reminder"%>
<%@ page import="dao.ReminderDAO"%>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

ReminderDAO dao = new ReminderDAO();
Reminder latest = dao.getLatestReminder(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Reminder</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#fff5f8;
}

.container{
    width:650px;
    margin:40px auto;
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 0 10px gray;
}

h2{
    text-align:center;
    color:#d63384;
}

input{
    width:100%;
    padding:10px;
    margin:10px 0;
    box-sizing:border-box;
}

button{
    width:100%;
    padding:12px;
    background:#d63384;
    color:white;
    border:none;
    border-radius:5px;
    font-size:16px;
    cursor:pointer;
}

button:hover{
    background:#b02a6d;
}

.card{
    margin-top:20px;
    padding:20px;
    background:#ffe6f2;
    border-radius:10px;
}

a{
    text-decoration:none;
    color:#d63384;
    font-weight:bold;
}

</style>

</head>

<body>

<div class="container">

<h2>⏰ Reminder</h2>

<form action="ReminderServlet" method="post">

<label>Reminder Title</label>

<input type="text" name="title" placeholder="Example: Drink Water" required>

<label>Reminder Time</label>

<input type="time" name="time" required>

<button type="submit">Save Reminder</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest Reminder</h3>

<p><b>Title:</b> <%= latest.getReminderTitle() %></p>

<p><b>Time:</b> <%= latest.getReminderTime() %></p>

</div>

<%
}
%>

<br>

<center>
<a href="dashboard.jsp">⬅ Back to Dashboard</a>
</center>

</div>

</body>
</html>