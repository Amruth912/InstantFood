<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Admin Login</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial,sans-serif;
}

body{

background:#f4f4f4;

display:flex;

justify-content:center;

align-items:center;

height:100vh;
}

.login{

background:white;

padding:40px;

width:400px;

border-radius:15px;

box-shadow:0 5px 20px rgba(0,0,0,.2);
}

h2{

text-align:center;

color:#ff5722;

margin-bottom:25px;
}

input{

width:100%;

padding:12px;

margin-top:15px;

border-radius:8px;

border:1px solid #ccc;
}

button{

width:100%;

margin-top:25px;

padding:12px;

border:none;

border-radius:8px;

background:#ff5722;

color:white;

font-size:18px;

cursor:pointer;
}

button:hover{

background:#e64a19;
}

</style>

</head>

<body>

<div class="login">

<h2>Admin Login</h2>
<%
String error = (String)request.getAttribute("error");

if(error != null){
%>

<p style="color:red;
text-align:center;
margin-bottom:15px;">

<%=error%>

</p>

<%
}
%>
<form action="adminLogin" method="post">

<input
type="text"
name="username"
placeholder="Username"
required>

<input
type="password"
name="password"
placeholder="Password"
required>

<button>

Login

</button>

</form>

</div>

</body>

</html>