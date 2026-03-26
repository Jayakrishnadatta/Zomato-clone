<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.zomato.model.Cart, com.zomato.model.CartItems, java.util.Map" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Cart - Andhra Ruchulu</title>
    <link rel="stylesheet" href="cart.css">
    <link rel="stylesheet" href="theme.css">
</head>
<body>
    <!-- Background Elements -->
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>
    <div class="bg-orb orb-3"></div>

    <div class="cart-container">
        <h1>Your Shopping Cart</h1>
        
        <div class="cart-items">
            <%
                Cart cart = (Cart) session.getAttribute("cart");
                if (cart == null || cart.getCarts().isEmpty()) {
            %>
                <p class="empty-cart">Your cart is empty.</p>
                <a href="<%= request.getContextPath() %>/restaurant" class="browse-btn">Browse Restaurants</a>
            <%
                } else {
                    float total = 0;
                    for (Map.Entry<Integer, CartItems> entry : cart.getCarts().entrySet()) {
                        CartItems item = entry.getValue();
                        float itemTotal = item.getPrice() * item.getQuantity();
                        total += itemTotal;
            %>
                <div class="cart-item">
                    <div class="item-info">
                        <h3><%= item.getName() %></h3>
                        <p class="price">₹<%= String.format("%.2f", item.getPrice()) %></p>
                    </div>
                    <div class="item-actions">
                        <form action="cart" method="post" class="update-form">
                            <input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
                            <input type="hidden" name="action" value="update">
                            
                            <div class="zomato-add-btn">
                                <button type="button" class="minus-btn" onclick="updateQty(this, -1)">
                                    <ion-icon name="remove-outline"></ion-icon>
                                </button>
                                <span class="qty-text"><%= item.getQuantity() %></span>
                                <button type="button" class="plus-btn" onclick="updateQty(this, 1)">
                                    <ion-icon name="add-outline"></ion-icon>
                                </button>
                            </div>
                            <input type="hidden" name="quantity" value="<%= item.getQuantity() %>">
                        </form>
                        <p class="item-total">₹<%= String.format("%.2f", itemTotal) %></p>
                        <a href="cart?action=remove&menuId=<%= item.getMenuId() %>" class="remove-btn">
                            <ion-icon name="trash-outline" style="font-size: 1.2rem;"></ion-icon>
                        </a>
                    </div>

                </div>
            <%
                    }
            %>
                <div class="cart-summary">
                    <h2>Total: ₹<%= String.format("%.2f", total) %></h2>
                    <div style="display: flex; gap: 15px; margin-top: 15px;">
                        <a href="menu?restaurantId=<%= session.getAttribute("lastRestaurantId") %>" class="add-more-btn">Add More Items</a>
                        <a href="<%= request.getContextPath() %>/checkout" class="checkout-btn">Proceed to Checkout</a>
                    </div>
                </div>
            <%
                }
            %>
        </div>
    </div>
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

        function updateQty(btn, delta) {
            const form = btn.closest('form');
            const qtyInput = form.querySelector('input[name="quantity"]');
            const qtyText = form.querySelector('.qty-text');
            
            let currentQty = parseInt(qtyInput.value);
            let newQty = currentQty + delta;
            
            if (newQty >= 1) {
                qtyInput.value = newQty;
                qtyText.textContent = newQty;
                form.submit();
            }
        }

    </script>
    <script type="module" src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.esm.js"></script>
    <script nomodule src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.js"></script>
</body>
</html>



