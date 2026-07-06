<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>GlowUp - Register</title>
</head>
<body>

<h2>User Registration</h2>

<form action="RegisterServlet" method="post">

    Full Name:<br>
    <input type="text" name="fullName" required><br><br>

    Email:<br>
    <input type="email" name="email" required><br><br>

    Password:<br>
    <input type="password" name="password" required><br><br>

    Phone:<br>
    <input type="text" name="phone"><br><br>

    Date of Birth:<br>
    <input type="date" name="dob"><br><br>

    <input type="submit" value="Register">

</form>

</body>
</html>