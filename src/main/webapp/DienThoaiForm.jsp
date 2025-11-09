<%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 10/24/2025
  Time: 10:40 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Them DT</title>
</head>
<body>
//int maDt, String tenDT, int nss, String cauHinh, int mancc, String hinhAnh
<form action="them" method="post" enctype="multipart/form-data">
    tendienthoai <input type="text" name="tenDt" required>
    Nam San Xuat <input type="text" name="nss" required>
    Cau Hinh <input type="text" name="cauHinh" required>
    Ma nha cung cung cap <input type="text" name="mancc" required>
    HinhAnh <input type="file" name="hinhAnh">
    <button type="submit">Them</button>


</form>
</body>
</html>
