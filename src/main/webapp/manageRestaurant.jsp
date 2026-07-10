<%@ page import="java.util.List"%>
<%@ page import="com.food.model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Restaurants</title>

<style>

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
    width:95%;
    margin:30px auto;
}

.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:25px;
}

.header h1{
    color:#ff5722;
}

.add-btn{
    background:#28a745;
    color:white;
    padding:12px 20px;
    text-decoration:none;
    border-radius:8px;
    font-weight:bold;
}

.add-btn:hover{
    background:#218838;
}

table{
    width:100%;
    border-collapse:collapse;
    background:white;
    box-shadow:0 5px 15px rgba(0,0,0,.15);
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
    background:#fafafa;
}

.edit-btn{

    background:#ffc107;
    color:black;

    padding:8px 15px;

    text-decoration:none;

    border-radius:5px;

    font-weight:bold;
}

.delete-btn{

    background:#dc3545;

    color:white;

    padding:8px 15px;

    text-decoration:none;

    border-radius:5px;

    font-weight:bold;
}

.edit-btn:hover{

    background:#e0a800;
}

.delete-btn:hover{

    background:#c82333;
}

.back-btn{

    display:inline-block;

    margin-top:25px;

    background:#ff5722;

    color:white;

    text-decoration:none;

    padding:12px 20px;

    border-radius:8px;
}

</style>

</head>

<body>

<div class="container">

<div class="header">

<h1>Manage Restaurants</h1>

<a href="addRestaurant.jsp" class="add-btn">

+ Add Restaurant

</a>

</div>

<table>

<tr>

<th>ID</th>

<th>Name</th>

<th>Cuisine</th>

<th>Address</th>

<th>Rating</th>

<th>Action</th>

</tr>

<%

List<Restaurant> restaurants =
(List<Restaurant>)request.getAttribute("restaurants");

if(restaurants!=null){

for(Restaurant r:restaurants){

%>

<tr>

<td><%=r.getRestaurantId()%></td>

<td><%=r.getRestaurantName()%></td>

<td><%=r.getCuisineType()%></td>

<td><%=r.getAddress()%></td>

<td><%=r.getRating()%></td>

<td>

<a class="edit-btn"
href="editRestaurant?id=<%=r.getRestaurantId()%>">
Edit
</a>

&nbsp;

<a class="delete-btn"
href="deleteRestaurant?id=<%=r.getRestaurantId()%>"
onclick="return confirm('Delete this restaurant?')">

Delete

</a>

</td>

</tr>

<%

}

}

%>

</table>

<a href="adminDashboard" class="back-btn">

← Back to Dashboard

</a>

</div>

</body>
</html>tml>