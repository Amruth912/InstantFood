<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Login</title>

<link rel="stylesheet" href="css/login.css">

<style>

.admin-link{

    text-align:center;

    margin-top:20px;
}

.admin-btn{

    display:inline-block;

    text-decoration:none;

    background:#333;

    color:white;

    padding:12px 25px;

    border-radius:8px;

    font-size:16px;

    font-weight:bold;

    transition:.3s;
}

.admin-btn:hover{

    background:#ff5722;

    transform:translateY(-2px);
}

.divider{

    display:flex;

    align-items:center;

    margin-top:20px;
}

.divider::before,
.divider::after{

    content:"";

    flex:1;

    border-bottom:1px solid rgba(255,255,255,.5);
}

.divider span{

    color:white;

    padding:0 12px;

    font-size:14px;

    font-weight:bold;
}

</style>

</head>

<body>

<div class="login-box">

<h2>User Login</h2>

<form action="login" method="post">

<div class="input-group">

<input
type="email"
name="email"
placeholder="Enter Email"
required>

</div>

<div class="input-group">

<input
type="password"
name="password"
placeholder="Enter Password"
required>

</div>

<button
type="submit"
class="btn">

Login

</button>

</form>

<div class="register-link">

<a href="register.jsp">

Create Account

</a>

</div>

<div class="divider">

<span>OR</span>

</div>

<div class="admin-link">

<a href="adminLogin.jsp"
class="admin-btn">

 Admin Login

</a>

</div>

</div>

</body>
</html>