<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Main Menu</title>
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
        <style>
            body {
                font-family: 'Poppins', sans-serif;
                background-color: #fafafa;
                text-align: center;
                margin-top: 50px;
            }

            h1 {
                color: #333;
                font-size: 30px;
                margin-bottom: 30px;
            }

            .container {
                display: flex;
                flex-direction: column;
                align-items: center;
                gap: 30px; /* Increased the gap between the links */
            }

            a {
                text-decoration: none;
                color: white;
                font-size: 18px;
                padding: 15px 35px;
                border-radius: 50px;
                font-weight: 600;
                display: inline-block;
                transition: all 0.3s ease;
                position: relative;
                margin-bottom: 20px; /* Added margin between each link */
            }

            /* Gradient background and animation for each link */
            .create-customer {
                background: linear-gradient(45deg, #FF6A00, #FF4500);
                box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
            }

            .display {
                background: linear-gradient(45deg, #00BFFF, #1E90FF);
                box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
            }

            .health {
                background: linear-gradient(45deg, #F44336, #E57373);
                box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
            }

            .life {
                background: linear-gradient(45deg, #FF9800, #FF5722);
                box-shadow: 0px 4px 12px rgba(0, 0, 0, 0.1);
            }

            /* Hover effects */
            a:hover {
                transform: translateY(-5px);
                box-shadow: 0px 10px 20px rgba(0, 0, 0, 0.2);
            }

            /* Adding icons to the links */
            a::before {
                content: url('https://img.icons8.com/ios-filled/50/FFFFFF/user.png'); /* Icon for each link */
                position: absolute;
                left: 15px;
                top: 50%;
                transform: translateY(-50%);
                width: 20px;
            }

            /* Space between icon and text */
            a {
                padding-left: 50px; /* Keep the icon padding */
            }

            a::after {
                content: " ";  /* Added this pseudo-element to create space */
                margin-left: 10px; /* Add space after icon */
            }

            /* Hover effect for icons */
            a:hover::before {
                transform: translateY(-50%) scale(1.2);
                transition: all 0.3s ease;
            }

        </style>
    </head>
    <body>
        <div class="container">
            <h1>Welcome to the Main Menu</h1>
            <a href="creatcust.html" class="create-customer">Create Customer</a>
            <a href="display.html" class="display">Display Customer</a>
            <a href="health.html" class="health">Health</a>
            <a href="life.html" class="life">Life</a>
        </div>
    </body>
</html>
