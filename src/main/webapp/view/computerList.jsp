<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 05/06/2026
  Time: 21:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sách máy tính </title>
</head>
<body>
<a href="${pageContext.request.contextPath}/computer/new">Them may tinh mơi</a>
<h2>Danh sách máy tính</h2>
<table>
  <tr>
    <th>ID</th>
    <th>Name</th>
    <th>brand</th>
    <th>Price</th>
    <c:forEach var="tempcomputer" items="${computers}">
  <tr>
    <td>${tempcomputer.id}</td>
    <td>${tempcomputer.name}</td>
    <td>${tempcomputer.brand}</td>
    <td>${tempcomputer.price}</td>
    <td>
      <a  class="bnt" href ="${pageContext.request.contextPath}/computer/edit?id=${tempcomputer.id}">Edit</a>
      <a class="bnt" href ="${pageContext.request.contextPath}/computer/delete?id=${tempcomputer.id}">Delete</a>
    </td>
  </tr>
  </c:forEach>
  </tr>

  <tr>
  </tr>
</table>
</body>
</html>

