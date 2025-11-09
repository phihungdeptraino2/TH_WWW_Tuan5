<%@ page import="java.util.List" %>
<%@ page import="fit.iuh.www_t5_tl.model.DienThoai" %><%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 10/24/2025
  Time: 3:59 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh Sach dien thoai </title>




</head>
<body>
<table border="1", width="100%">
    <tr>
        <th>Mã ĐT</th>
        <th>Tên điện thoại</th>
        <th>Năm sản xuất</th>
        <th>Cấu hình</th>
        <th>Nhà cung cấp</th>
        <th>Hình ảnh</th>
    </tr>
<%
    List<DienThoai> list= (List<DienThoai>) request.getAttribute("list");
    if(list!=null){
        for(DienThoai dt :list){ %>

    <tr>
        <td><%=dt.getMaDt()%></td>
        <td><%=dt.getTenDT()%></td>
        <td><%=dt.getNss()%></td>
        <td><%=dt.getCauHinh()%></td>
        <td><%=dt.getMancc()%></td>
        <td><img src="uploads/<%= dt.getHinhAnh() %>" width="100"></td>

    </tr>

    <%
        }
    }
%>

</table>
</body>
</html>
