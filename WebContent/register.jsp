<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<head>
<title>User Registration</title>
<style>
body{font-family:Arial;background:#f4f6f7;}
form{width:400px;margin:auto;background:#fff;padding:20px;border-radius:8px;}
input,textarea,select{width:100%;padding:8px;margin:6px 0;}
button{background:#28a745;color:white;padding:10px;border:none;width:100%;}
</style>
</head>
<body>
<h2>Online Shopping System - Registration</h2>
<form action="RegisterServlet" method="post">
FullName:<input type="text" name="name" required><br><br>
Email:<input type="email" name="email" required><br><br>
Password:<input type="password" name="password" required><br><br>
Age:<input type="number" name="age" required><br><br>
Phone:<input type="number" name="phone" required><br><br>
Address:<input type="text" name="address" required><br><br>
<input type="submit" value="Register">
</form>
<br>
<a href="login.jsp">Already Registered? Login</a>
</body>
</html>