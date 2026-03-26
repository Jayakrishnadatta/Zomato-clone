<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Account - Andhra Ruchulu</title>
    <link rel="stylesheet" href="theme.css">
    <link rel="stylesheet" href="register.css">
</head>
<body>
    <!-- Background Elements -->
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>
    <div class="bg-orb orb-3"></div>

    <div class="register-container">
        <div class="brand-section">
            <h1 class="brand-name">Andhra Ruchulu</h1>
        </div>

        <form action="<%= request.getContextPath() %>/register" method="post" class="register-form">
            <h2>Start Your Journey</h2>
            <p>Join the community of authentic spice lovers</p>
            
            <div class="input-grid">
                <div class="input-group">
                    <label for="name">Full Name</label>
                    <input type="text" id="name" name="name" required maxlength="30" placeholder="e.g. Ramesh G">
                </div>
                
                <div class="input-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" name="email" maxlength="50" placeholder="name@example.com">
                </div>
                
                <div class="input-group">
                    <label for="password">Choose Password</label>
                    <input type="password" id="password" name="password" required maxlength="25" placeholder="Minimum 6 characters">
                </div>
                
                <div class="input-group">
                    <label for="phoneNum">Phone Number</label>
                    <input type="tel" id="phoneNum" name="phoneNum" required maxlength="10" pattern="[0-9]{10}" placeholder="10-digit number">
                </div>
            </div>

            <div class="input-group full-width">
                <label for="address">Primary Address</label>
                <textarea id="address" name="address" maxlength="50" placeholder="Your street and area details"></textarea>
            </div>
            
            <div class="input-group full-width">
                <label for="role">My Spicy Role</label>
                <select id="role" name="role">
                    <option value="user">Food Lover (User)</option>
                    <option value="captain">Delivery Pro (Captain)</option>
                    <option value="admin">Restaurant Partner (Admin)</option>
                </select>
            </div>

            <button type="submit" class="register-btn">Create My Feast Profile</button>
            <p class="login-link">Already a member? <a href="<%= request.getContextPath() %>/login">Login instead</a></p>
        </form>
    </div>

    <!-- Theme Switcher Button -->
    <button class="theme-switcher-btn" id="themeToggle" title="Switch Theme"><ion-icon name="moon-outline"></ion-icon></button>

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
