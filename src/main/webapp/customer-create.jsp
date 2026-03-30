<%--
  Created by IntelliJ IDEA.
  User: wanbi
  Date: 30/3/26
  Time: 19:35
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="customers" method="post">
    <label for="name">customerNumber:</label>
    <input type="text" id="customerNumber" name="customerNumber" required><br><br>

    <label for="customerName">customerName:</label>
    <input type="text" id="customerName" name="customerName" required><br><br>

    <label for="contactLastName">contactLastName:</label>
    <input type="text" id="contactLastName" name="contactLastName" required><br><br>

    <label for="contactFirstName">contactFirstName:</label>
    <input type="text" id="contactFirstName" name="contactFirstName" required><br><br>

    <label for="phone">phone:</label>
    <input type="text" id="phone" name="phone" required><br><br>

    <label for="addressLine1">addressLine1:</label>
    <input type="text" id="addressLine1" name="addressLine1" required><br><br>

    <label for="city">city:</label>
    <input type="text" id="city" name="city" required><br><br>

    <label for="country">country:</label>
    <input type="text" id="country" name="country" required><br><br>

    <input type="submit" value="Create Customer">
</form>
</body>
</html>
