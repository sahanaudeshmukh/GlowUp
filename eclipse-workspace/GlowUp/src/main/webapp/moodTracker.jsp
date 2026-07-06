<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%@ page import="model.Mood" %>
<%@ page import="dao.MoodDAO" %>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

MoodDAO dao = new MoodDAO();
Mood latest = dao.getLatestMood(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Mood Tracker</title>

<style>

body{
    font-family: Arial;
    background:#fff8dc;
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
    color:#ff9800;
}

select{
    width:100%;
    padding:10px;
    margin:10px 0;
}

button{
    width:100%;
    padding:12px;
    background:#ff9800;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#e68900;
}

.card{
    margin-top:20px;
    padding:20px;
    background:#fff3cd;
    border-radius:10px;
}

a{
    text-decoration:none;
    color:#ff9800;
    font-weight:bold;
}

</style>

</head>

<body>

<div class="container">

<h2>😊 Mood Tracker</h2>

<form action="MoodServlet" method="post">

<label>Select Your Mood</label>

<select name="mood" required>

<option value="">-- Select Mood --</option>

<option value="Happy">😊 Happy</option>

<option value="Neutral">😐 Neutral</option>

<option value="Sad">😔 Sad</option>

<option value="Angry">😡 Angry</option>

<option value="Tired">😴 Tired</option>

</select>

<button type="submit">
Save Mood
</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest Mood</h3>

<p><b>Date:</b> <%= latest.getMoodDate() %></p>

<p><b>Mood:</b> <%= latest.getMood() %></p>

<p><b>Suggestion:</b></p>

<p><%= latest.getSuggestion() %></p>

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