<%@page import="java.util.List"%>
<%@page import="com.food.model.Order"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Manage Orders</title>

<link rel="stylesheet" href="css/theme.css">

<style>

.table-box{

width:95%;
margin:40px auto;
background:white;
padding:30px;
border-radius:20px;
box-shadow:0 10px 25px rgba(0,0,0,.15);

}

table{

width:100%;
border-collapse:collapse;

}

th{

background:#ff5722;
color:white;
padding:15px;

}

td{

padding:15px;
text-align:center;
border-bottom:1px solid #ddd;

}

tr:hover{

background:#fff5f2;

}

.status{

padding:8px 15px;
border-radius:20px;
background:#4caf50;
color:white;
font-weight:bold;

}

.update-btn{

padding:10px 18px;
background:#ff5722;
color:white;
border:none;
border-radius:8px;
cursor:pointer;

}

.update-btn:hover{

background:#e64a19;

}

select{

padding:10px;
border-radius:8px;
border:1px solid #ccc;
font-size:15px;
width:180px;

}

</style>

</head>

<body>

<div class="navbar">

<a class="logo">

&#9775; InstantFood Admin

</a>

<div class="nav-links">

<a href="adminDashboard">Dashboard</a>

<a href="adminLogout">Logout</a>

</div>

</div>

<h1 class="page-title">

 Manage Orders

</h1>

<div class="table-box">

<table>

<tr>

<th>Order ID</th>

<th>User ID</th>

<th>Total</th>

<th>Payment</th>

<th>Status</th>

<th>Date</th>

<th>Action</th>

</tr>

<%

List<Order> orderList =
(List<Order>)request.getAttribute("orderList");

if(orderList!=null){

for(Order o:orderList){

%>

<tr>

<td><%=o.getOrderId()%></td>

<td><%=o.getUserId()%></td>

<td>Rs <%=o.getTotalAmount()%></td>

<td><%=o.getPaymentMethod()%></td>

<td>

<span class="status">

<%=o.getOrderStatus()%>

</span>

</td>

<td>

<form action="updateOrderStatus" method="post">

<input
type="hidden"
name="orderId"
value="<%=o.getOrderId()%>">

<select name="status">

<option
<%=o.getOrderStatus().equals("Placed")?"selected":""%>>

Placed

</option>

<option
<%=o.getOrderStatus().equals("Preparing")?"selected":""%>>

Preparing

</option>

<option
<%=o.getOrderStatus().equals("Out For Delivery")?"selected":""%>>

Out For Delivery

</option>

<option
<%=o.getOrderStatus().equals("Delivered")?"selected":""%>>

Delivered

</option>

</select>

<br><br>

<button class="update-btn">

Save

</button>

</form>

</td>

</tr>

<%

}

}

%>

</table>

</div>

</body>

</html>