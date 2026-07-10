<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>

<link rel="stylesheet" href="css/register.css">

</head>

<body>

<div class="register-box">

<h2>Create Account</h2>

<form action="register" method="post">

<div class="input-group">
<input type="text" name="name"
placeholder="Enter Full Name" required>
</div>

<div class="input-group">
<input type="email" name="email"
placeholder="Enter Email" required>
</div>

<div class="input-group">
<input type="password" name="password"
placeholder="Enter Password" required>
</div>

<div class="input-group">
<input type="text" name="phone"
placeholder="Enter Phone Number" required>
</div>

<div class="input-group">
<textarea name="address"
placeholder="Enter Address"></textarea>
</div>

<button class="btn" type="submit">
Register
</button>

</form>

<div class="login-link">
<a href="login.jsp">Already have an account? Login</a>
</div>

</div>

</body>
</html>