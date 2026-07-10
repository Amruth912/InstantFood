<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Restaurant</title>

<style>

body{

background:#f5f5f5;
font-family:Arial;
}

.container{

width:500px;
margin:40px auto;
background:white;
padding:30px;
border-radius:15px;
box-shadow:0 5px 15px rgba(0,0,0,.2);
}

h1{

text-align:center;
color:#ff5722;
margin-bottom:25px;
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
border-radius:8px;
border:1px solid #ccc;
}

button{

margin-top:25px;
width:100%;
padding:14px;
background:#28a745;
color:white;
border:none;
border-radius:8px;
font-size:18px;
cursor:pointer;
}

button:hover{

background:#218838;
}

</style>

</head>

<body>

<div class="container">

<h1>Add Restaurant</h1>

<form action="addRestaurant" method="post">

<label>Restaurant Name</label>

<input type="text"
name="name"
required>

<label>Cuisine</label>

<input type="text"
name="cuisine"
required>

<label>Address</label>

<input type="text"
name="address"
required>

<label>Rating</label>

<input type="number"
step="0.1"
name="rating"
required>

<label>Image Name</label>

<input type="text"
name="image"
placeholder="example.jpg"
required>

<button>

Add Restaurant

</button>

</form>

</div>

</body>
</html>