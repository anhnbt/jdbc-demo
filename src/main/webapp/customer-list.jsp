<%--
  Created by IntelliJ IDEA.
  User: wanbi
  Date: 30/3/26
  Time: 19:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Customer List</title>
</head>
<body>
<h1>Customer List</h1>
<a href="customers?action=create">Create</a>
<table border="1">
  <tr>
    <th>ID</th>
    <th>Name</th>
    <th>Phone</th>
    <th>Country</th>
  </tr>
  <c:forEach items="${customers}" var="customer">
    <tr>
      <td>${customer.id}</td>
      <td>${customer.name}</td>
      <td>${customer.phone}</td>
      <td>${customer.country}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
