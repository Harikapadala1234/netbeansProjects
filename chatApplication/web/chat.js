function sendMessage() {
    var message = document.getElementById("messageInput").value;
    var roomId = 1;  // Example room ID
    var sender = "User1";  // Example sender

    // Send the message via AJAX
    var xhr = new XMLHttpRequest();
    xhr.open("POST", "chat", true);  // This should match the servlet URL
    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
    xhr.onreadystatechange = function () {
        if (xhr.readyState == 4 && xhr.status == 200) {
            alert("Message Sent");
            // Clear the message input
            document.getElementById("messageInput").value = '';
            // Optionally update messages in real-time
            getMessages();
        }
    };
    xhr.send("sender=" + sender + "&text=" + encodeURIComponent(message) + "&room_id=" + roomId);
}