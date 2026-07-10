<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Successful</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{

    background:#f5f5f5;

    display:flex;
    justify-content:center;
    align-items:center;

    height:100vh;
}

.card{

    background:white;

    padding:50px;

    border-radius:15px;

    text-align:center;

    box-shadow:0 10px 25px rgba(0,0,0,.15);

    width:500px;
}

.tick{

    font-size:90px;

    color:#28a745;

    margin-bottom:20px;
}

h1{

    color:#28a745;

    margin-top:20px;
}

p{

    margin-top:15px;

    font-size:18px;

    color:#555;
}

.btn{

    margin-top:30px;

    display:inline-block;

    background:#ff5722;

    color:white;

    padding:14px 30px;

    text-decoration:none;

    border-radius:8px;

    font-size:18px;
}

.btn:hover{

    background:#e64a19;
}

</style>

</head>

<body>

<div class="card">

<div class="tick">
    <i class="fa-solid fa-circle-check"></i>
</div>

<h1>Order Placed Successfully!</h1>

<p>
Thank you for ordering with InstantFood.
</p>

<p>
Your delicious food is preparing.
</p>

<a href="restaurants" class="btn">

Order More

</a>

<br><br>

<a href="orders" class="btn">

My Orders

</a>

</div>

</body>
</html>