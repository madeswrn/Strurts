<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Theater</title>
<script>
function addTheater() {
    // Get form values using getElementById
    const name = document.getElementById('theaterName').value.trim();
    const area = document.getElementById('theaterArea').value.trim();

    if (!name || !area) {
        alert("Please fill out all fields.");
        return;
    }

    const theaterData = {
        name: name,
        area: area
    };

    fetch('addTheater.action', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(theaterData)
    })
    .then(response => {
        if (!response.ok) {s
            throw new Error("Failed to add theater");
        }
        return response.json();
    })
    .then(data => {
        console.log("Server response:", data);
        alert("Theater added successfully!");
        // Optional redirect
        window.location.href = "list.action";
    })
    .catch(error => {
        console.error("Error:", error);
        alert("Error adding theater. Please try again.");
    }); 
    console.log("add theater");
}
</script>
</head>
<body>
    <h1>Add Theater</h1>
    
    <label>Theater Name:</label>
    <input type="text" id="theaterName"/> <br><br>
    
    <label>Theater Area:</label>
    <input type="text" id="theaterArea"/> <br><br>
    
    <button onclick="addTheater()">Add</button>
</body>
</html>
