<%@ page import="java.util.List" %>
<%@ page import="com.food.model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>InstantFood - Restaurants</title>

<link rel="stylesheet" href="css/theme.css">
<link rel="stylesheet" href="css/navbar.css">

<style>

.view-btn{

    display:inline-block;

    margin-top:20px;

    background:linear-gradient(135deg,#ff6b35,#ff5722);

    color:white;

    text-decoration:none;

    padding:14px 30px;

    border-radius:40px;

    font-size:17px;

    font-weight:bold;

    transition:.3s;

    box-shadow:0 8px 20px rgba(255,87,34,.35);
}

.view-btn:hover{

    transform:translateY(-4px);

    background:linear-gradient(135deg,#ff5722,#ff3d00);

    box-shadow:0 15px 30px rgba(255,87,34,.45);
}

</style>

</head>

<script>

function searchRestaurant(){

    let input =
    document.getElementById("searchInput").value.toLowerCase();

    let cards =
    document.getElementsByClassName("restaurant-card");

    for(let i=0;i<cards.length;i++){

        let title =
        cards[i].querySelector("h2").innerText.toLowerCase();

        let cuisine =
        cards[i].querySelectorAll("p")[0].innerText.toLowerCase();

        let address =
        cards[i].querySelectorAll("p")[1].innerText.toLowerCase();

        if(title.includes(input)
        || cuisine.includes(input)
        || address.includes(input)){

            cards[i].style.display="block";

        }
        else{

            cards[i].style.display="none";

        }

    }

}

</script>

<body>

<!-- Navbar -->

<div class="navbar">

<a href="restaurants" class="logo">

&#9775; <span>InstantFood</span>

</a>

<div class="nav-links">

<a href="restaurants">&#127968; Home</a>

<a href="cart">&#128722; Cart</a>

<a href="orders">&#128203; Orders</a>

<a href="profile">&#129333; Profile</a>

<a href="logout">&#128244; Logout</a>

</div>

</div>


<!-- Title -->

<h1 class="page-title">

 Discover Amazing Restaurants

</h1>


<!-- Search -->

<div class="search-box">

<input
type="text"
id="searchInput"
placeholder="&#128269; Search Restaurants..."
onkeyup="searchRestaurant()">

</div>


<!-- Restaurant Grid -->

<div class="grid">

<%

List<Restaurant> restaurants =
(List<Restaurant>)request.getAttribute("restaurants");

if(restaurants!=null){

for(Restaurant r:restaurants){

String imageUrl="";

String restaurant =
r.getRestaurantName().toLowerCase();

if(restaurant.contains("udupi")){
imageUrl="images/restaurants/udupii.png";
}
else if(restaurant.contains("pizza hut")){
imageUrl="images/restaurants/pizzahut.jpg";
}
else if(restaurant.contains("empire")){
imageUrl="images/restaurants/empire.png";
}
else if(restaurant.contains("meghana")){
imageUrl="images/restaurants/meghana.png";
}
else if(restaurant.contains("burger king")){
imageUrl="images/restaurants/burgerking.jpg";
}
else if(restaurant.contains("kfc")){
imageUrl="images/restaurants/kfc.jpg";
}
else if(restaurant.contains("dominos")){
imageUrl="images/restaurants/dominos.jpg";
}
else if(restaurant.contains("a2b")){
imageUrl="images/restaurants/a2b.png";
}
else if(restaurant.contains("bbq nation")){
imageUrl="images/restaurants/bbq.jpg";
}
else if(restaurant.contains("truffles")){
imageUrl="images/restaurants/truffles.avif";
}
else{
imageUrl="images/restaurants/default.jpg";
}

%>

<div class="card restaurant-card">

<img
src="<%=imageUrl%>"
alt="<%=r.getRestaurantName()%>">

<div class="card-content">

<h2>

<%=r.getRestaurantName()%>

</h2>

<p>

&#127828; <b>Cuisine :</b>

<%=r.getCuisineType()%>

</p>

<p>

&#128681; <b>Location :</b>

<%=r.getAddress()%>

</p>

<div class="rating">

	&#11088; <%=r.getRating()%>

</div>

<br>

<a
class="view-btn"
href="menu?restaurantId=<%=r.getRestaurantId()%>">

View Menu &#8594; 

</a>

</div>

</div>

<%

}

}

%>

</div>


<!-- Footer -->

<div class="footer">

<h2>

&#9775; InstantFood

</h2>

<br>

Delivering Happiness One Meal At A Time &#129505;

<br><br>

&#169; 2026 InstantFood. All Rights Reserved.

</div>

</body>

</html>