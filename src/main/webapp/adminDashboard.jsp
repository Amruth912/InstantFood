<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#f4f6f9;
}

.header{

    height:70px;

    background:#ff5722;

    color:white;

    display:flex;

    justify-content:space-between;

    align-items:center;

    padding:0 40px;

    box-shadow:0 4px 10px rgba(0,0,0,.2);
}

.header h2{

    font-size:30px;
}

.logout{

    text-decoration:none;

    color:white;

    background:#d84315;

    padding:10px 20px;

    border-radius:8px;

    font-weight:bold;

    transition:.3s;
}

.logout:hover{

    background:#bf360c;
}

.container{

    width:92%;

    margin:40px auto;
}

.cards{

    display:grid;

    grid-template-columns:repeat(4,1fr);

    gap:25px;
}

.card{

    color:white;

    padding:30px;

    border-radius:15px;

    text-align:center;

    box-shadow:0 6px 15px rgba(0,0,0,.15);

    transition:.3s;
}

.card:hover{

    transform:translateY(-5px);
}

.users{

    background:#3498db;
}

.restaurants{

    background:#27ae60;
}

.orders{

    background:#f39c12;
}

.revenue{

    background:#9b59b6;
}

.card h3{

    font-size:22px;

    margin-bottom:15px;
}

.card h1{

    font-size:40px;
}

.menu{

    margin-top:50px;

    display:grid;

    grid-template-columns:repeat(2,1fr);

    gap:25px;
}

.menu a{

    text-decoration:none;

    background:white;

    color:#333;

    padding:30px;

    border-radius:15px;

    text-align:center;

    font-size:22px;

    font-weight:bold;

    box-shadow:0 5px 15px rgba(0,0,0,.15);

    transition:.3s;
}

.menu a:hover{

    background:#ff5722;

    color:white;

    transform:scale(1.03);
}

</style>

</head>

<body>

<div class="header">

<h2>&#9775; InstantFood Admin Dashboard</h2>

<a href="adminLogout" class="logout">

Logout

</a>

</div>

<div class="container">

<div class="cards">

<div class="card users">

<h3> Total Users</h3>

<h1>

<%=request.getAttribute("totalUsers")%>

</h1>

</div>

<div class="card restaurants">

<h3> Restaurants</h3>

<h1>

<%=request.getAttribute("totalRestaurants")%>

</h1>

</div>

<div class="card orders">

<h3> Orders</h3>

<h1>

<%=request.getAttribute("totalOrders")%>

</h1>

</div>

<div class="card revenue">

<h3> Revenue</h3>

<h1>

Rs <%=request.getAttribute("totalRevenue")%>

</h1>

</div>

</div>

<div class="menu">

<a href="manageOrders">

 Manage Orders

</a>

<a href="manageUsers">

 Manage Users

</a>

</div>

</div>

</body>
</html>