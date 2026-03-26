<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import = "java.util.List,com.zomato.model.Menu,com.zomato.model.Cart" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>Menu - Andhra Ruchulu</title>
<link rel="stylesheet" href="menu.css" />
<link rel="stylesheet" href="theme.css" />
</head>
<body>
    <!-- Background Elements -->
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>
    <div class="bg-orb orb-3"></div>

	<header>
		<h2 class="brand-title">Andhra<span>Ruchulu</span></h2>

		<nav>
			<div class="serach-bar">
				<div class="search-input-group">
					<span><ion-icon name="location-outline"></ion-icon></span> <input
						type="text" class="location" placeholder="Location" />
				</div>
				<div class="search-input-group">
					<span><ion-icon name="search-outline"></ion-icon></span> <input
						type="text" placeholder="Search menu..." />
				</div>
			</div>
			<a href="<%= request.getContextPath() %>/restaurant">Restaurants</a>
			<a href="<%= request.getContextPath() %>/cart"><ion-icon name="cart-outline" style="font-size: 24px; vertical-align: middle; margin-right: 5px;"></ion-icon>Cart</a>
			<a href="<%= request.getContextPath() %>/register.jsp">Sign Up</a>
			<a href="<%= request.getContextPath() %>/login">Login</a>

		</nav>
	</header>

	<section class="menu-categories">
		<button class="category-btn active">All</button>
		<button class="category-btn">Starters</button>
		<button class="category-btn">Main Course</button>
		<button class="category-btn">Desserts</button>
		<button class="category-btn">Beverages</button>
	</section>

	<%
		String message = request.getParameter("msg");
		if("success".equals(message)) {
	%>
		<div style="background: rgba(57, 255, 20, 0.1); color: var(--secondary-orange); padding: 15px; text-align: center; margin: 20px auto; max-width: 600px; border-radius: 12px; border: 1px solid var(--secondary-orange); animation: slideDown 0.5s ease; backdrop-filter: blur(10px); font-weight: 700;">
			<ion-icon name="checkmark-circle-outline"></ion-icon> Item added to cart successfully!
		</div>
	<% } %>

		<main class="menu-container">
	<%
    			List<Menu>   menuByRestaurant=(List<Menu>)request.getAttribute("menuByRestaurant");
    			if (menuByRestaurant != null) {	
    		for( Menu  menu:menuByRestaurant)
    		{
    %>

	
		<!-- Item 1 -->
		<div class="menu-card">
			<div class="card-image">
				<img src="<%= request.getContextPath() + menu.getImage() %>"
     alt="<%= menu.getItemName() %>" />
				 <span class="badge available"><%= menu.getIsAvailable() %></span>
			</div>
			<div class="card-content">
				<div class="card-header">
					<h3 class="item-name"><%= menu.getItemName() %></h3>
					<span class="item-price">₹ <%= menu.getPrice() %></span>
				</div>
				<p class="item-desc"><%= menu.getDescription() %></p>
				<div class="card-footer">
					<span class="category-tag"><%= menu.getCategory() %></span>
					<form action="<%= request.getContextPath() %>/cart" method="post">
					<input type="hidden" name="menuId" value="<%=menu.getMenuId() %>" >
					<input type="hidden" name="name" value="<%=menu.getItemName() %>" >
					<input type="hidden" name="price" value="<%=menu.getPrice() %>" >
					<input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>" >
					<input type="hidden" name="action" value="add" >
                    
                    <%
						Cart cartInMenu = (Cart) session.getAttribute("cart");
						int currentQty = 1;
						boolean isInCart = false;
						if (cartInMenu != null && cartInMenu.getCarts().containsKey(menu.getMenuId())) {
							currentQty = cartInMenu.getCarts().get(menu.getMenuId()).getQuantity();
							isInCart = true;
						}
					%>
                    
                    <div class="zomato-add-btn">
                        <button type="button" class="minus-btn"><ion-icon name="remove-outline"></ion-icon></button>
                        <button type="submit" class="add-text-btn"><%= isInCart ? currentQty : "ADD" %></button>
                        <button type="button" class="plus-btn"><ion-icon name="add-outline"></ion-icon></button>
                    </div>
                    <input type="hidden" name="quantity" class="qty-input" value="<%= currentQty %>">
					</form>
					
				</div>
			</div>
		</div>
	

	<%
    }
    }
    %>
	</main>

	<script>
		document.querySelectorAll('.menu-card').forEach(card => {
			const plusBtn = card.querySelector('.plus-btn');
			const minusBtn = card.querySelector('.minus-btn');
			const qtyText = card.querySelector('.add-text-btn');
			const qtyInput = card.querySelector('.qty-input');
			
			// Initialize count based on hidden input value or current text
			let count = parseInt(qtyInput.value) || 1;
			let isInitial = (qtyText.textContent.trim() === "ADD");

			if (plusBtn) {
				plusBtn.addEventListener('click', (e) => {
					e.preventDefault();
					e.stopPropagation();
					
					if (isInitial) {
						isInitial = false;
						count = 1; // Or stays 1
					}
					
					count++;
					if (count > 10) count = 10;
					
					qtyText.textContent = count;
					qtyInput.value = count;
				});
			}
			
			if (minusBtn) {
				minusBtn.addEventListener('click', (e) => {
					e.preventDefault();
					e.stopPropagation();
					
					if (count > 1) {
						count--;
						qtyText.textContent = count;
						qtyInput.value = count;
					} 
					// Never goes below 1 or returns to 'ADD' once it's been active
				});
			}

			if (qtyText) {
				qtyText.addEventListener('click', () => {
					if (qtyText.textContent.trim() === "ADD") {
						qtyText.textContent = "1";
						qtyInput.value = 1;
					}
					// Form will submit normally since it's type="submit"
				});
			}
		});
	</script>
	<button class="theme-switcher-btn" id="themeToggle"><ion-icon name="moon-outline"></ion-icon></button>

    <script>
        const themeToggle = document.getElementById('themeToggle');
        const icon = themeToggle.querySelector('ion-icon');
        
        // Check for saved theme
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



