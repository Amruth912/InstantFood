<%@ page import="java.util.List"%>
<%@ page import="com.food.model.Order"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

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
    width:85%;
    margin:40px auto;
}

h1{
    text-align:center;
    color:#ff5722;
    margin-bottom:30px;
}

.order-card{

    background:white;

    padding:25px;

    border-radius:15px;

    margin-bottom:20px;

    box-shadow:0 5px 15px rgba(0,0,0,.12);

    transition:.3s;
}

.order-card:hover{

    transform:translateY(-3px);

    box-shadow:0 10px 25px rgba(0,0,0,.15);
}

.row{

    display:flex;

    justify-content:space-between;

    margin:12px 0;
}

.label{

    font-weight:bold;

    color:#555;
}

.status{

    background:#28a745;

    color:white;

    padding:6px 15px;

    border-radius:20px;

    font-size:14px;

    font-weight:bold;
}

.amount{

    color:#ff5722;

    font-size:22px;

    font-weight:bold;
}

.home-btn{

    display:block;

    width:220px;

    margin:30px auto;

    text-align:center;

    text-decoration:none;

    background:#ff5722;

    color:white;

    padding:15px;

    border-radius:10px;

    font-size:18px;
}

.home-btn:hover{

    background:#e64a19;
}

.clear-btn{

    float:right;

    margin-bottom:20px;

    padding:12px 22px;

    background:#d32f2f;

    color:white;

    border:none;

    border-radius:8px;

    cursor:pointer;

    font-size:16px;

    font-weight:bold;

    transition:.3s;
}

.clear-btn:hover{

    background:#b71c1c;

    transform:scale(1.05);
}
.empty{

    text-align:center;

    color:gray;

    font-size:24px;

    margin-top:80px;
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

<a href="restaurants">Home</a>

<a href="cart">Cart</a>

<a href="orders">Orders</a>

<a href="profile">Profile</a>

<a href="logout">Logout</a>

</div>

</div>
<form action="clearHistory" method="post"
      onsubmit="return confirm('Are you sure you want to clear your order history?');">

    <button class="clear-btn" type="submit">
         Clear Order History
    </button>

</form>

<div class="container">

<h1>My Orders</h1>

<%

List<Order> orderList =
(List<Order>)request.getAttribute("orderList");

if(orderList!=null && !orderList.isEmpty()){

for(Order order : orderList){

%>

<div class="order-card">

<div class="row">

<div>

<span class="label">

Order ID :

</span>

#<%=order.getOrderId()%>

</div>

<div class="status">

<%=order.getOrderStatus()%>

</div>

</div>

<div class="row">

<div>

<span class="label">

Payment :

</span>

<%=order.getPaymentMethod()%>

</div>

<div>

<span class="label">

Amount :

</span>

<span class="amount">

&#8377;<%=String.format("%.2f",order.getTotalAmount())%>

</span>

</div>


</div>

<div class="row">

<div>

<span class="label">

Address :

</span>

<%=order.getDeliveryAddress()%>

</div>

</div>

<div class="row">

<div>

<span class="label">

Date :

</span>

<%=order.getOrderDate()%>

</div>

</div>

</div>

<%

}

}else{

%>

<div class="empty">

No Orders Found

</div>

<%

}

%>

<a href="restaurants" class="home-btn">

Continue Shopping

</a>

</div>

</body>
</html>