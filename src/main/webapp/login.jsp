<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Andhra Ruchulu</title>
    <link rel="stylesheet" href="theme.css">
    <link rel="stylesheet" href="login.css">
</head>
<body>
    <!-- Background Elements -->
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>
    <div class="bg-orb orb-3"></div>

    <div class="login-container">
        <div class="brand-section">
            <h1 class="brand-name">Andhra Ruchulu</h1>
        </div>

        <form action="<%= request.getContextPath() %>/login" method="post" class="login-form">
            <h2>Welcome Back</h2>
            <p>Savor the authentic taste of Andhra</p>
            
            <% 
                String error = request.getParameter("error");
                if ("invalid".equals(error)) {
            %>
                <div class="error-msg" style="color: var(--primary-red); margin-bottom: 20px; font-weight: 600;">
                    Invalid email or password. Please try again.
                </div>
            <% } %>

            <div class="input-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" required placeholder="Enter your email">
            </div>
            <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required placeholder="Enter your password">
            </div>
            
            <button type="submit" class="login-btn">Login to Feast</button>
            <p class="register-link">New to Andhra Ruchulu? <a href="<%= request.getContextPath() %>/register.jsp">Create Account</a></p>

        </form>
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


