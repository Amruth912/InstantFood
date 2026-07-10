<%@ page import="java.util.List"%>
<%@ page import="com.food.model.CartItem"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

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

    width:90%;
    margin:40px auto;

    display:flex;
    gap:30px;
}

.left{

    width:65%;
}

.right{

    width:35%;
}

.box{

    background:white;

    border-radius:15px;

    padding:25px;

    margin-bottom:25px;

    box-shadow:0 5px 15px rgba(0,0,0,.12);
}

h2{

    color:#ff5722;

    margin-bottom:20px;
}

label{

    display:block;

    margin-top:15px;

    font-weight:bold;
}

input[type=text],
textarea{

    width:100%;

    padding:12px;

    margin-top:8px;

    border:1px solid #ddd;

    border-radius:8px;

    font-size:16px;
}

textarea{

    resize:none;

    height:100px;
}

.payment{

    margin-top:15px;
}

.payment label{

    display:block;

    margin-bottom:10px;

    font-weight:normal;
}

.order-item{

    display:flex;

    justify-content:space-between;

    margin-bottom:15px;

    border-bottom:1px solid #eee;

    padding-bottom:10px;
}

.total{

    font-size:22px;

    font-weight:bold;

    color:#ff5722;

    margin-top:20px;
}

.place-btn{

    width:100%;

    padding:15px;

    margin-top:25px;

    border:none;

    border-radius:10px;

    background:#ff5722;

    color:white;

    font-size:20px;

    cursor:pointer;
}

.place-btn:hover{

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
<%

List<CartItem> cartList =
(List<CartItem>)request.getAttribute("cartList");

double grandTotal=0;

%>

<form action="placeOrder" method="post">

<div class="container">

<div class="left">

<div class="box">

<h2>Delivery Address</h2>

<label>Name</label>

<input type="text"
name="name"
required>

<label>Phone</label>

<input type="text"
name="phone"
required>

<label>Address</label>

<textarea
name="address"
required></textarea>

</div>

<div class="box">

<h2>Payment Method</h2>

<div class="payment">

<label>

<input type="radio"
name="payment"
value="Cash On Delivery"
checked>

Cash On Delivery

</label>

<label>

<input type="radio"
name="payment"
value="UPI">

UPI

</label>

<label>

<input type="radio"
name="payment"
value="Card">

Credit / Debit Card

</label>

</div>

</div>

</div>

<div class="right">

<div class="box">

<h2>Order Summary</h2>

<%

if(cartList!=null){

for(CartItem item:cartList){

grandTotal+=item.getTotalPrice();

%>

<div class="order-item">

<div>

<b><%=item.getItemName()%></b>

<br>

Qty : <%=item.getQuantity()%>

</div>

<div>

&#8377;<%=item.getTotalPrice()%>

</div>

</div>

<%

}

}

%>

<div class="total">

Grand Total

<br><br>

&#8377;<%=grandTotal%>

</div>

<button class="place-btn">

Place Order

</button>

</div>

</div>

</div>

</form>

</body>
</html>