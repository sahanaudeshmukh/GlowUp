<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="model.User"%>

<%
User user = (User)session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - My Profile</title>

<style>
body{
    font-family:Arial;
    background:#ffeef5;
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
    border-radius:5px;
    cursor:pointer;
}

button:hover{
    background:#b0266d;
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

<h2>👤 My Profile</h2>

<form action="UpdateProfileServlet" method="post">

<input type="hidden" name="userId"
value="<%=user.getUserId()%>">

<label>Full Name</label>
<input type="text" name="fullName"
value="<%=user.getFullName()%>" required>

<label>Email</label>
<input type="email"
value="<%=user.getEmail()%>"
readonly>

<label>Phone</label>
<input type="text" name="phone"
value="<%=user.getPhone()%>" required>

<label>Date of Birth</label>
<input type="date" name="dob"
value="<%=user.getDateOfBirth()%>" required>

<button type="submit">
Update Profile
</button>

</form>

<br>

<center>

<a href="dashboard.jsp">
⬅ Back to Dashboard
</a>

</center>

</div>

</body>
</html>