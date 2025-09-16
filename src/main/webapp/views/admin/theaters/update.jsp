<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<h2>Update Theater</h2>
<form action="updateTheater.action" method="post">
    <input type="hidden" name="theaterr.theater_id" value="${theaterr.theater_id}" />

    <label>Name:</label>
    <input type="text" name="theaterr.name" value="${theaterr.name}" />

    <label>Area:</label>
    <input type="text" name="theaterr.area" value="${theaterr.area}" />

    <button type="submit">Update</button>
</form>
</body>
</html>