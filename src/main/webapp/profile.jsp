<%@ page import="com.food.model.User"%>

<%
User user = (User)request.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

<style>

*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial,sans-serif;
}

body{

background:#f4f4f4;

}

.container{

width:500px;

margin:50px auto;

background:white;

padding:30px;

border-radius:15px;

box-shadow:0 5px 15px rgba(0,0,0,.2);

}

h1{

text-align:center;

color:#ff5722;

margin-bottom:30px;

}

label{

display:block;

margin-top:15px;

font-weight:bold;

}

input{

width:100%;

padding:12px;

margin-top:8px;

border:1px solid #ddd;

border-radius:8px;

font-size:16px;

}

button{

width:100%;

margin-top:25px;

padding:14px;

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
<link rel="stylesheet" href="css/navbar.css">

<div class="navbar">

<a href="restaurants" class="logo">

&#9775; InstantFood

</a>

<div class="nav-links">

<a href="restaurants">&#127968; Home</a>

<a href="cart">&#128722; Cart</a>

<a href="orders">&#128203; Orders</a>

<a href="profile">&#129333; Profile</a>

<a href="logout">&#128244; Logout</a>

</div>

</div>
<div class="container">

<h1>My Profile</h1>

<form action="updateProfile" method="post">

<input type="hidden"
name="userId"
value="<%=user.getUserId()%>">

<label>Name</label>

<input type="text"
name="name"
value="<%=user.getName()%>"
required>

<label>Email</label>

<input type="email"
name="email"
value="<%=user.getEmail()%>"
required>

<label>Phone</label>

<input type="text"
name="phone"
value="<%=user.getPhone()%>"
required>

<label>Address</label>

<input type="text"
name="address"
value="<%=user.getAddress()%>"
required>

<button>

Update Profile

</button>

</form>

</div>

</body>
</html>