<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>GlowUp - Login</title>
</head>
<body>

<h2>User Login</h2>

<form action="LoginServlet" method="post">

    Email:<br>
    <input type="email" name="email" required><br><br>

    Password:<br>
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">

</form>

</body>
</html>