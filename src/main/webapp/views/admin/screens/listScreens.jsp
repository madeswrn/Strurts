<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Screens List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 20px;
        }
        .container {
            max-width: 900px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
        }
        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }
        .top-bar {
            text-align: right;
            margin-bottom: 20px;
        }
        .btn {
            background: #007bff;
            color: white;
            border: none;
            padding: 8px 14px;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
            transition: background 0.2s;
            text-decoration: none; /* For the link-based buttons */
            display: inline-block;
        }
        .btn:hover {
            background: #0056b3;
        }
        .btn.delete {
            background: #dc3545;
        }
        .btn.delete:hover {
            background: #a71d2a;
        }
        .btn.update {
            background: #28a745;
        }
        .btn.update:hover {
            background: #1e7e34;
        }
        .screen-list {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 20px;
            list-style: none;
            padding: 0;
        }
        .screen-card {
            background: #eef3f9;
            padding: 20px;
            border-radius: 10px;
            border-left: 5px solid #007bff;
            display: flex;
            flex-direction: column;
        }
        .screen-card h3 {
            margin-top: 0;
            color: #222;
        }
        .screen-card p {
            margin: 5px 0;
            color: #555;
        }
        .card-actions {
            margin-top: auto;
            display: flex;
            gap: 10px;
        }
        .no-screens {
            text-align: center;
            color: #888;
            font-size: 1.2em;
        }
    </style>
</head>
<body>

<div class="container">
    <s:if test="theaterName != null">
        <h1>Screens for Theater: <s:property value="theaterName"/></h1>
    </s:if>
    <s:else>
        <h1>Screens List</h1>
    </s:else>

    <div class="top-bar">
        <s:url var="addUrl" action="addScreenForm">
            <s:param name="theaterId" value="theaterId"/>
        </s:url>
        <a href="<s:property value="#addUrl"/>" class="btn">➕ Add Screen</a>
    </div>

    <s:if test="screens != null && screens.size > 0">
        <ul class="screen-list">
            <s:iterator value="screens">
                <li class="screen-card">
                    <h3><s:property value="name"/></h3>
                    <p><strong>Screen ID:</strong> <s:property value="screenId"/></p>
                    <p><strong>Total Seats:</strong> <s:property value="totalSeats"/></p>
                    <p><strong>Theater ID:</strong> <s:property value="theater.theater_id"/></p>
                    <div class="card-actions">
                        <s:url var="updateUrl" action="updateScreenForm">
                            <s:param name="screenId" value="screenId"/>
                        </s:url>
                        <a href="<s:property value="#updateUrl"/>" class="btn update">Update</a>

                        <s:url var="deleteUrl" action="deleteScreen">
                            <s:param name="screenId" value="screenId"/>
                        </s:url>
                        <a href="<s:property value="#deleteUrl"/>" class="btn delete" onclick="return confirm('Are you sure you want to delete this screen?');">Delete</a>
                    </div>
                </li>
            </s:iterator>
        </ul>
    </s:if>
    <s:else>
        <p class="no-screens">No screens found for this theater.</p>
    </s:else>
</div>

</body>
</html>