<%@ page import="java.util.List" %>
<%@ page import="com.food.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant Menu</title>
<style>

.cart-btn{

    width:170px;

    height:48px;

    margin-top:15px;

    background:linear-gradient(135deg,#ff5722,#ff9800);

    color:white;

    border:none;

    border-radius:10px;

    font-size:17px;

    font-weight:bold;

    cursor:pointer;

    transition:.3s;

    box-shadow:0 6px 15px rgba(255,87,34,.35);
}

.cart-btn:hover{

    transform:translateY(-3px);

    background:linear-gradient(135deg,#ff3d00,#ff9800);

    box-shadow:0 10px 20px rgba(255,87,34,.45);
}

.cart-btn:active{

    transform:scale(.96);
}
</style>
<link rel="stylesheet"
href="css/menu.css">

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
<h1>Restaurant Menu</h1>

<div class="menu-container">

<%
List<Menu> menuList =
(List<Menu>)request.getAttribute("menuList");

if(menuList != null){

for(Menu m : menuList){
%>

<div class="menu-card">

<img src="images/foods/<%=m.getImagePath()%>"
     class="food-img"
     alt="<%=m.getItemName()%>">

<div class="menu-content">

<h2><%=m.getItemName()%></h2>

<p><%=m.getDescription()%></p>

<p class="price">
&#8377;<%=m.getPrice()%>
</p>

<p>
Category :
<%=m.getCategory()%>
</p>

<form action="addToCart" method="post">

    <input type="hidden"
           name="menuId"
           value="<%=m.getMenuId()%>">

    <input type="hidden"
           name="quantity"
           value="1">

    <button type="submit" class="cart-btn">
    Add To Cart
</button>

</form>

</div>

</div>

<%
}
}
%>

</div>

</body>
</html>