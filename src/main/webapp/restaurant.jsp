<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.zomato.model.Restaurant"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurant Details</title>
<link rel="stylesheet" href="restaurant.css">
<link rel="stylesheet" href="theme.css">
</head>
<body>
    <!-- Background Elements -->
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>
    <div class="bg-orb orb-3"></div>

	<header>
		<h2 class="brand-title">Andhra Ruchulu<span>.</span></h2>

		<nav>
			<div class="serach-bar">
				<div class="search-input-group">
					<span><ion-icon name="location-outline"></ion-icon></span> <input
						type="text" class="location" placeholder="Location"></input>
				</div>
				<div class="search-input-group">
					<span><ion-icon name="search-outline"></ion-icon></span> <input
						type="text" placeholder="Search restaurants..."></input>
				</div>
			</div>
			<a href="<%= request.getContextPath() %>/restaurant">Restaurants</a>
			<a href="<%= request.getContextPath() %>/cart"><ion-icon name="cart-outline" style="font-size: 24px; vertical-align: middle; margin-right: 5px;"></ion-icon>Cart</a>
			<a href="<%= request.getContextPath() %>/register.jsp">Sign Up</a>
			<a href="<%= request.getContextPath() %>/login"><ion-icon name="log-in-outline" style="font-size: 24px; vertical-align: middle; margin-right: 5px;"></ion-icon>Login</a>
		</nav>
	</header>

	<main>
		<%
		List<Restaurant> allRestaurant = (List<Restaurant>) request.getAttribute("allRestaurant");

		if (allRestaurant != null && !allRestaurant.isEmpty()) {
			for (Restaurant restaurant : allRestaurant) {
		%>

		<a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>">
			<div class="restaurant-card">
				<img src="<%=request.getContextPath() + restaurant.getImage()%>"
					alt="<%=restaurant.getName()%>">

				<div class="restaurant-details">
					<div class="card-row">
						<h2><%=restaurant.getName()%></h2>
						<p class="rating"><%=restaurant.getRating()%>/5
						</p>
					</div>

					<div class="card-row">
						<p class="address"><%=restaurant.getAddress()%></p>
						<p class="cuisine">Multi Cuisine</p>
					</div>

					<p class="description">
						<%=restaurant.getDescription()%>
					</p>
				</div>
			</div>
		</a>

		<%
		}
		} else {
		%>
		<p>No restaurants found.</p>
		<%
		}
		%>
	</main>

    <button class="theme-switcher-btn" id="themeToggle"><ion-icon name="moon-outline"></ion-icon></button>

    <script>
        const themeToggle = document.getElementById('themeToggle');
        const icon = themeToggle.querySelector('ion-icon');
        
        const savedTheme = localStorage.getItem('theme') || 'light';
        document.documentElement.setAttribute('data-theme', savedTheme);
        updateIcon(savedTheme);

        themeToggle.addEventListener('click', () => {
            const currentTheme = document.documentElement.getAttribute('data-theme');
            const newTheme = currentTheme === 'dark' ? 'light' : 'dark';
            document.documentElement.setAttribute('data-theme', newTheme);
            localStorage.setItem('theme', newTheme);
            updateIcon(newTheme);
        });

        function updateIcon(theme) {
            icon.setAttribute('name', theme === 'dark' ? 'sunny-outline' : 'moon-outline');
        }
    </script>
	<script type="module"
		src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.esm.js"></script>
	<script nomodule
		src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.js"></script>

</body>
</html>