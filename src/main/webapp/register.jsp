<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Account - Swadisht</title>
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
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 220 60" width="220" height="60" style="margin-bottom: 2rem;">
              <defs>
                <linearGradient id="navBg" x1="0%" y1="0%" x2="100%" y2="100%">
                  <stop offset="0%" style="stop-color:#7B1020"/>
                  <stop offset="100%" style="stop-color:#5C0A14"/>
                </linearGradient>
                <linearGradient id="goldMetal" x1="0%" y1="0%" x2="100%" y2="100%">
                  <stop offset="0%" style="stop-color:#F5D060"/>
                  <stop offset="35%" style="stop-color:#FFFBCC"/>
                  <stop offset="70%" style="stop-color:#C8960C"/>
                  <stop offset="100%" style="stop-color:#F5D060"/>
                </linearGradient>
                <linearGradient id="petalGrad" x1="0%" y1="100%" x2="0%" y2="0%">
                  <stop offset="0%" style="stop-color:#FFB700"/>
                  <stop offset="55%" style="stop-color:#FFE87A"/>
                  <stop offset="100%" style="stop-color:#FFFDE0"/>
                </linearGradient>
                <filter id="glow" x="-40%" y="-40%" width="180%" height="180%">
                  <feGaussianBlur stdDeviation="2" result="blur"/>
                  <feMerge>
                    <feMergeNode in="blur"/>
                    <feMergeNode in="SourceGraphic"/>
                  </feMerge>
                </filter>
                <filter id="textGlow" x="-10%" y="-20%" width="120%" height="140%">
                  <feGaussianBlur stdDeviation="1.5" result="blur"/>
                  <feMerge>
                    <feMergeNode in="blur"/>
                    <feMergeNode in="SourceGraphic"/>
                  </feMerge>
                </filter>
              </defs>
              <rect width="220" height="60" rx="14" fill="url(#navBg)"/>
              <rect width="220" height="1.5" rx="1" fill="#FFD700" opacity="0.5"/>
              <g transform="translate(36,32)" filter="url(#glow)">
                <ellipse rx="5" ry="14" fill="url(#petalGrad)" opacity="0.45" transform="rotate(-42) translate(0,-4)"/>
                <ellipse rx="5" ry="14" fill="url(#petalGrad)" opacity="0.45" transform="rotate(42) translate(0,-4)"/>
                <ellipse rx="5.5" ry="15" fill="url(#petalGrad)" opacity="0.72" transform="rotate(-22) translate(0,-3)"/>
                <ellipse rx="5.5" ry="15" fill="url(#petalGrad)" opacity="0.72" transform="rotate(22) translate(0,-3)"/>
                <ellipse rx="6" ry="17" fill="url(#petalGrad)" transform="translate(0,-2)"/>
                <line x1="0" y1="4" x2="0" y2="-18" stroke="#C8960C" stroke-width="0.7" opacity="0.45"/>
                <line x1="0" y1="4" x2="-5" y2="-16" stroke="#C8960C" stroke-width="0.4" opacity="0.35" transform="rotate(-22)"/>
                <line x1="0" y1="4" x2="-5" y2="-16" stroke="#C8960C" stroke-width="0.4" opacity="0.35" transform="rotate(22)"/>
                <ellipse cx="0" cy="7" rx="11" ry="4.5" fill="#C8960C" opacity="0.85"/>
                <ellipse cx="0" cy="6" rx="8" ry="3" fill="#FFD700"/>
                <circle cx="0" cy="5" r="1.8" fill="#7B3F00"/>
                <circle cx="-3.5" cy="6.5" r="1.1" fill="#8B4513" opacity="0.9"/>
                <circle cx="3.5" cy="6.5" r="1.1" fill="#8B4513" opacity="0.9"/>
                <path d="M9,5 Q18,2 22,-5 Q25,-11 22,-18" stroke="url(#goldMetal)" stroke-width="3.5" stroke-linecap="round" fill="none"/>
                <path d="M9,4.2 Q18,1.2 22,-5.8 Q24,-11.5 21,-18" stroke="#FFFBCC" stroke-width="1" stroke-linecap="round" fill="none" opacity="0.55"/>
                <ellipse cx="21" cy="-21" rx="6.5" ry="4.5" fill="url(#goldMetal)" transform="rotate(-30,21,-21)"/>
                <ellipse cx="21" cy="-21" rx="4" ry="2.5" fill="#8B6914" opacity="0.38" transform="rotate(-30,21,-21)"/>
              </g>
              <line x1="72" y1="12" x2="72" y2="48" stroke="#FFD700" stroke-width="0.8" opacity="0.35"/>
              <text x="84" y="38" font-family="Georgia, serif" font-size="26" font-weight="700" fill="#FFD700" letter-spacing="2" filter="url(#textGlow)">Swadisht</text>
              <text x="86" y="52" font-family="Georgia, serif" font-size="9" fill="#FFCBA4" letter-spacing="3" opacity="0.8">स्वादिष्ट</text>
            </svg>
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
