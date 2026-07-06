<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User"%>
<%@ page import="model.Exercise"%>
<%@ page import="dao.ExerciseDAO"%>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

ExerciseDAO dao = new ExerciseDAO();
Exercise latest = dao.getLatestExercise(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Exercise Planner</title>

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

select{
    width:100%;
    padding:10px;
    margin:15px 0;
}

button{
    width:100%;
    padding:12px;
    background:#d63384;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#b0266d;
}

.card{
    margin-top:20px;
    background:#ffe6f2;
    padding:20px;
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

<h2>🏋️ Exercise Planner</h2>

<form action="ExerciseServlet" method="post">

<label>Select Your Goal</label>

<select name="goal" required>

<option value="">-- Select Goal --</option>
<option value="Weight Loss">Weight Loss</option>
<option value="Weight Gain">Weight Gain</option>
<option value="Flexibility">Flexibility</option>
<option value="General Fitness">General Fitness</option>

</select>

<button type="submit">Get Exercise Plan</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest Exercise Plan</h3>

<p><b>Date:</b> <%= latest.getCreatedDate() %></p>

<p><b>Goal:</b> <%= latest.getGoal() %></p>

<p><b>Exercise Plan:</b></p>

<p><%= latest.getExercisePlan() %></p>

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