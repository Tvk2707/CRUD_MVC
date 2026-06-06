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
  <title>Editcomputer</title>
</head>
<body>
<h2> Edit computer</h2>
<form action="${pageContext.request.contextPath}/computer/update" method="post">
  <table>
    <tr>
      <td><label>id</label></td>
      <td><input type="text" name="id" value="${computer.id}" readonly></td>
    </tr>
    <tr>
      <td><label>Name</label></td>
      <td><input type="text" name="name" value="${computer.name}"></td>
    </tr>
    <tr>
      <td><label>brand</label></td>
      <td><input type="text" name="brand" value="${computer.brand}"></td>
    </tr>
    <tr>
      <td><label>price</label></td>
      <td><input type="text" name="price" value="${computer.price}"></td>
    </tr>
    <tr>
      <td>
        <input type="submit" value="Save">
      </td>
    </tr>

  </table>

</form>

</body>
</html>
