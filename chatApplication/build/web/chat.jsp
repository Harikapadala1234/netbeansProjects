<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chat Room</title>
    <style>
        /* Basic reset */
        body, h1, h2, p {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
        }

        /* Body styling */
        body {
            background-color: #f4f7f6;
            color: #333;
            font-size: 16px;
            line-height: 1.5;
            padding: 20px;
        }

        /* Main container */
        .chat-container {
            max-width: 800px;
            margin: 0 auto;
            padding: 20px;
            background-color: #fff;
            border-radius: 8px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }

        /* Chat header */
        h1 {
            font-size: 2em;
            text-align: center;
            color: #4CAF50;
            margin-bottom: 20px;
        }

        h2 {
            font-size: 1.5em;
            margin-bottom: 10px;
            color: #4CAF50;
        }

        /* Form styling */
        form {
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        input[type="text"],
        textarea {
            padding: 10px;
            font-size: 1em;
            border: 1px solid #ddd;
            border-radius: 4px;
            width: 100%;
            box-sizing: border-box;
        }

        input[type="text"]:focus,
        textarea:focus {
            border-color: #4CAF50;
            outline: none;
        }

        button[type="submit"] {
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 1.2em;
            transition: background-color 0.3s ease;
        }

        button[type="submit"]:hover {
            background-color: #45a049;
        }

        /* Messages area */
        #messages {
            margin-top: 30px;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 6px;
            height: 300px;
            overflow-y: auto;
            background-color: #f9f9f9;
        }

        .message {
            padding: 10px;
            margin-bottom: 10px;
            background-color: #e1f5e1;
            border-radius: 6px;
        }

        .message b {
            color: #4CAF50;
        }

        .message i {
            font-size: 0.9em;
            color: #888;
        }

        /* Scrollbar styling */
        #messages::-webkit-scrollbar {
            width: 8px;
        }

        #messages::-webkit-scrollbar-thumb {
            background-color: #ddd;
            border-radius: 4px;
        }

        #messages::-webkit-scrollbar-track {
            background-color: #f1f1f1;
        }

        /* Center the form elements */
        .form-container {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }
    </style>
</head>

<body>

    <div class="chat-container">
        <h1>Chat Room</h1>

        <form action="chatservlet" method="POST">
            <div class="form-container">
                <input type="text" name="sender" placeholder="Enter your name" required><br>
                <textarea name="text" placeholder="Type your message..." required></textarea><br>
                <input type="hidden" name="room_id" value="1"><!-- Room ID -->
                <button type="submit">Send Message</button>
            </div>
        </form>

        <h2>Messages:</h2>
        <div id="messages">
            <!-- Messages will be displayed here -->
        </div>
    </div>

</body>

</html>