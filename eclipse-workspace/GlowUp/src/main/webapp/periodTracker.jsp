<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%@ page import="model.Period" %>
<%@ page import="dao.PeriodDAO" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

PeriodDAO dao = new PeriodDAO();
Period latest = dao.getLatestPeriod(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Period Tracker</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#fff0f5;
}

.container{
    width:550px;
    margin:40px auto;
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 0 12px gray;
}

h2{
    text-align:center;
    color:#d63384;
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
    border-radius:6px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#b0266d;
}

.card{
    margin-top:25px;
    background:#ffe6f2;
    padding:20px;
    border-radius:10px;
}

.card p{
    font-size:17px;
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

<h2>🌸 Period Tracker 🌸</h2>

<form action="PeriodServlet" method="post">

<label>Last Period Date</label>

<input type="date" name="lastPeriodDate" required>

<label>Cycle Length (Days)</label>

<input type="number" name="cycleLength" value="28" required>

<label>Period Length (Days)</label>

<input type="number" name="periodLength" value="5" required>

<button type="submit">Save Details</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>🌷 Your Latest Record</h3>

<p><b>🩸 Last Period Date:</b> <%= latest.getLastPeriodDate() %></p>

<p><b>🔄 Cycle Length:</b> <%= latest.getCycleLength() %> days</p>

<p><b>🌸 Period Length:</b> <%= latest.getPeriodLength() %> days</p>

<hr>

<h3>✨ Prediction</h3>

<p><b>📅 Next Expected Period:</b> <%= latest.getNextPeriodDate() %></p>

<p><b>🌼 Ovulation Day:</b> <%= latest.getOvulationDate() %></p>

<p><b>💕 Fertile Window:</b> <%= latest.getFertileStart() %> to <%= latest.getFertileEnd() %></p>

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