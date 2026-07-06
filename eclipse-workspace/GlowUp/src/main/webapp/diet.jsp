<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User"%>
<%@ page import="model.Diet"%>
<%@ page import="dao.DietDAO"%>

<%
User user = (User) session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}

DietDAO dao = new DietDAO();
Diet latest = dao.getLatestDiet(user.getUserId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Diet Planner</title>

<style>

body{
    font-family: Arial, sans-serif;
    background:#fff8f8;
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

<h2>🥗 Diet Planner</h2>

<form action="DietServlet" method="post">

<label>Select Your Goal</label>

<select name="goal" required>

<option value="">-- Select Goal --</option>
<option value="Weight Loss">Weight Loss</option>
<option value="Weight Gain">Weight Gain</option>
<option value="Maintain Weight">Maintain Weight</option>

</select>

<button type="submit">Get Diet Plan</button>

</form>

<%
if(latest != null){
%>

<div class="card">

<h3>Your Latest Diet Plan</h3>

<p><b>Date:</b> <%= latest.getCreatedDate() %></p>

<p><b>Goal:</b> <%= latest.getGoal() %></p>

<p><b>Diet Plan:</b></p>

<p><%= latest.getDietPlan() %></p>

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