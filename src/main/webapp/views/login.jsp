<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset=""UTF-8">
<title>login screen</title>
<script type="text/javascript">
function sendJson(){
	const data={
			 email : document.getElementById('email').value,
			password :document.getElementById('password').value
	};
	console.log(data+"user input");
	fetch('loggin',{
        method: 'POST',
        headers: {
            'Content-Type': 'application/json' 
        },
        body: JSON.stringify(data)  
    })
    .then(response => response.json())
    .then(data => {
    	 if (data.redirectUrl) {
    		    window.location.href = data.redirectUrl; 
    		  } else if (data.fieldErrors || data.actionErrors) {
    		    console.log('Validation errors:', data.fieldErrors);
    		  } else {
    		    console.error('login failed', data.message);
    		  }
    })
    .catch(error => {
        console.error('Error:', error);
        alert('Failed to login');
    });
}
</script>
</head>
<body>
<h1> login screen </h1>
<label>email</label> <span></span> <input type="text" id="email"/> <br></br>
<label>password</label> <span></span> <input type="password" id="password"/><br></br>
<button onclick="sendJson()" type="button" > login</button>
<s:a href="demo">SignUp</s:a>
</body>
</html>