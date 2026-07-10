<%@ page import="java.util.List" %>
<%@ page import="com.food.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping Cart</title>

<style>
 
 .qty{

    display:flex;
    align-items:center;
    gap:15px;

    margin-top:20px;
}

.qty-btn{

    width:25px;
    height:25px;

    border:none;

    background:#ff5722;

    color:black;

    font-size:24px;

    

    border-radius:20%;

    cursor:pointer;

    transition:.3s;
}

.qty-btn:hover{

    background:#e64a19;

    transform:scale(1.1);
}

.qty-number{

    font-size:22px;

    font-weight:bold;

    width:35px;

    text-align:center;
}
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#f5f5f5;
}

.container{
    width:80%;
    margin:40px auto;
}

h1{
    text-align:center;
    color:#ff5722;
    margin-bottom:30px;
}

.cart-card{

    display:flex;
    align-items:center;
    justify-content:space-between;

    background:white;
    margin-bottom:20px;
    padding:20px;

    border-radius:15px;

    box-shadow:0 8px 20px rgba(0,0,0,.12);
}

.cart-left{

    display:flex;
    align-items:center;
}

.cart-left img{

    width:150px;
    height:120px;

    object-fit:cover;

    border-radius:12px;
}

.details{

    margin-left:25px;
}

.details h2{

    margin-bottom:10px;
}

.price{

    color:green;
    font-size:24px;
    font-weight:bold;
    margin-top:10px;
}

.qty{

    margin-top:10px;
}

.qty span{

    font-size:18px;
    font-weight:bold;
}

.remove-btn{

    margin-top:15px;

    background:#ff4444;
    color:white;

    border:none;

    padding:10px 18px;

    border-radius:8px;

    cursor:pointer;
}

.remove-btn:hover{

    background:#e53935;
}

.total-box{

    background:white;

    padding:25px;

    border-radius:15px;

    box-shadow:0 8px 20px rgba(0,0,0,.12);

    text-align:right;

    margin-top:30px;
}

.checkout{

    margin-top:20px;

    padding:14px 35px;

    border:none;

    border-radius:8px;

    background:#ff5722;

    color:white;

    font-size:18px;

    cursor:pointer;
}

.checkout:hover{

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

<h1>Your Shopping Cart</h1>

<%

List<CartItem> cartList =
(List<CartItem>)request.getAttribute("cartList");

double grandTotal=0;

if(cartList!=null && !cartList.isEmpty()){

for(CartItem item:cartList){

grandTotal+=item.getTotalPrice();

%>

<div class="cart-card">

<div class="cart-left">

<img src="images/foods/<%=item.getImagePath()%>"
     class="food-img"
     alt="<%=item.getItemName()%>">

<div class="details">

<h2><%=item.getItemName()%></h2>

<p class="price">
&#8377;<%=item.getPrice()%>
</p>

<div class="qty">

<form action="updateCart" method="post" style="display:inline;">

<input type="hidden"
name="menuId"
value="<%=item.getMenuId()%>">

<input type="hidden"
name="quantity"
value="<%=item.getQuantity()-1%>">

<button class="qty-btn">&minus;</button>

</form>

<span style="padding:10px;font-weight:bold;">

<%=item.getQuantity()%>

</span>

<form action="updateCart" method="post" style="display:inline;">

<input type="hidden"
name="menuId"
value="<%=item.getMenuId()%>">

<input type="hidden"
name="quantity"
value="<%=item.getQuantity()+1%>">

<button class="qty-btn">&plus;</button>

</form>

</div>

</div>

</div>

<div>

<h2>

&#8377;<%=String.format("%.2f", item.getTotalPrice())%>

</h2>

<br>

<form action="removeCart" method="post">

<input type="hidden"
name="menuId"
value="<%=item.getMenuId()%>">

<button class="remove-btn">

Remove

</button>

</form>

</div>

</div>

<%

}

}else{

%>

<h2 style="text-align:center;color:gray">

Your Cart is Empty

</h2>

<%

}

%>

<div class="total-box">

<h2>

Grand Total :
&#8377;<%=String.format("%.2f", grandTotal)%>

</h2>

<br>

<a href="checkout">

<button class="checkout">

Proceed To Checkout

</button>

</a>

</div>

</div>

</body>
</html>