<script>
    // Function to fetch messages from the server dynamically
    function fetchMessages() {
        var roomId = document.querySelector('[name="room_id"]').value;
        var xhr = new XMLHttpRequest();
        xhr.open('GET', 'GetMessagesServlet?room_id=' + roomId, true);
        xhr.onreadystatechange = function () {
            if (xhr.readyState === 4 && xhr.status === 200) {
                // Parse the JSON response
                var messages = JSON.parse(xhr.responseText);
                var messageContainer = document.getElementById('messages');
                messageContainer.innerHTML = ''; // Clear previous messages
                
                // Loop through each message and display it
                messages.forEach(function (message) {
                    var div = document.createElement('div');
                    div.classList.add('message');
                    div.innerHTML = "<b>" + message.sender + "</b>: " + message.text + " <i>" + message.timestamp + "</i>";
                    messageContainer.appendChild(div);
                });
            }
        };
        xhr.send();
        

    // Fetch messages every 3 seconds
    setInterval(fetchMessages, 3000);

    // Initial fetch when the page loads
    window.onload = fetchMessages;
</script>