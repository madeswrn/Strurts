<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
<head>
<meta charset="UTF-8">
<title>Sign Up Screen</title>
<script>
function sendJSON() {
    const user = {
        username: document.getElementsByName('user.username')[0].value,
        password: document.getElementsByName('user.password')[0].value,
        email: document.getElementsByName('user.email')[0].value,
        phone: document.getElementsByName('user.phone')[0].value,
        role:"user"
    };

    fetch('signUp.action', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json' 
        },
        body: JSON.stringify(user)  
    })
    .then(response => response.json())
    .then(data => {
    	 if (data.redirectUrl) {
    		    window.location.href = data.redirectUrl;  // redirect browser to login page
    		  } else if (data.fieldErrors || data.actionErrors) {
    		    // handle validation errors
    		    console.log('Validation errors:', data.fieldErrors);
    		  } else {
    		    console.error('Signup failed', data.message);
    		  }
    })
    .catch(error => {
        console.error('Error:', error);
        alert('Failed to sign up');
    });
}
</script>
</head>

<body>
    <label>Username:</label>
    <input type="text" name="user.username" /><br/>
    <label>Password:</label>
    <input type="password" name="user.password" /><br/>
    <label>Email:</label>
    <input type="text" name="user.email" /><br/>
    <label>Phone:</label>
    <input type="text" name="user.phone" /><br/>
    <button onclick="sendJSON()">Sign Up</button>
</body>
</html>
    