<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - Andhra Ruchulu</title>
    <link rel="stylesheet" href="checkout.css">
    <link rel="stylesheet" href="theme.css">
</head>
<body>
     <!-- Background Elements -->
     <div class="bg-orb orb-1"></div>
     <div class="bg-orb orb-2"></div>
     <div class="bg-orb orb-3"></div>

    <div class="checkout-container">
        <%
            String status = request.getParameter("status");
            if ("success".equals(status)) {
        %>
            <div class="success-message">
                <h1>Order is placed</h1>
                <p>Thank you for choosing Andhra Ruchulu! Your food is being prepared and will be delivered soon.</p>
                <a href="<%= request.getContextPath() %>/restaurant" class="home-btn">Order More Dishes</a>
            </div>
        <%
            } else {
        %>
            <h1>Checkout</h1>
            <div class="checkout-form-container">
                <form action="checkout" method="post" class="checkout-form">
                    <div class="input-group">
                        <label for="address">Delivery Address</label>
                        <textarea id="address" name="address" required placeholder="Enter your full address"></textarea>
                    </div>
                    
                    <div class="input-group">
                        <label for="payment">Payment Method</label>
                        <select id="payment" name="payment" required>
                            <option value="cash">Cash on Delivery</option>
                            <option value="card">Credit/Debit Card</option>
                            <option value="upi">UPI / Online Wallet</option>
                        </select>
                    </div>
                    
                    <button type="submit" class="place-order-btn">Place Your Order</button>
                    <a href="cart" class="back-to-cart">Return to Cart</a>
                </form>
            </div>
        <%
            }
        %>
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
    </script>
    <script type="module" src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.esm.js"></script>
    <script nomodule src="https://unpkg.com/ionicons@7.1.0/dist/ionicons/ionicons.js"></script>
</body>
</html>



