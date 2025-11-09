<%@ page import="fit.iuh.www_t5_tl.model.DienThoai" %><%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 10/25/2025
  Time: 11:10 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    DienThoai d= (DienThoai) request.getAttribute("dienthoai");
%>
<form action="sua" method="post">
    madienthoai <input type="text" name="maDt" value="<%=d.getMaDt()%>">
    tendienthoai <input type="text" name="tenDt" value="<%=d.getTenDT()%>">
    Nam San Xuat <input type="text" name="nss" value="<%=d.getNss()%> ">
    Cau Hinh <input type="text" name="cauHinh" value="<%=d.getCauHinh()%>">
    Ma nha cung cung cap <input type="text" name="mancc" value="<%=d.getMancc()%>">
    HinhAnh <input type="file" name="hinhAnh" value="<%=d.getHinhAnh()%>">
    <button type="submit">Sua</button>

</form>
</body>
</html>
