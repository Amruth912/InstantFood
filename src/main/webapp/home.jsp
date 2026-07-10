<%@ page import="com.food.model.User" %>

<%
User user =
(User)session.getAttribute("loggedUser");

if(user == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>
<body>
<link rel="stylesheet" href="css/navbar.css">

<div class="navbar">

<a href="restaurants" class="logo">

&#9775; InstantFood

</a>

<div class="nav-links">

<a href="restaurants">Home</a>

<a href="cart">Cart</a>

<a href="orders">Orders</a>

<a href="profile">Profile</a>

<a href="logout">Logout</a>

</div>

</div>
<h1>Welcome <%= user.getName() %></h1>

<h3>Email : <%= user.getEmail() %></h3>
<a href="profile">
    <button class="nav-btn">Profile</button>
</a>
</body>
</html>