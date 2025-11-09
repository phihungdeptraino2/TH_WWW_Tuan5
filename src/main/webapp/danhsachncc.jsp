<%@ page import="fit.iuh.www_t5_tl.model.DienThoai" %>
<%@ page import="java.util.List" %>
<%@ page import="fit.iuh.www_t5_tl.model.NhaCungCap" %>
<%@ page import="fit.iuh.www_t5_tl.dao.DienThhoaiDao" %>
<%@ page import="fit.iuh.www_t5_tl.dao.impl.DienThoaiDao_impl" %><%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 10/24/2025
  Time: 6:09 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form method="get" action="danhsachncc">
  <label>
Nhap ma ncc
  </label>
  <input type="text" name="tenncc">
  <button type="submit">kiemtra</button>
</form>zz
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
    DienThhoaiDao dienThhoaiDao=new DienThoaiDao_impl();
    if(list!=null){
      for(DienThoai dt :list){
        NhaCungCap ncc=dienThhoaiDao.getNhaCungCap(dt.getMancc());


  %>

  <tr>
    <td><%=dt.getMaDt()%></td>
    <td><%=dt.getTenDT()%></td>
    <td><%=dt.getNss()%></td>
    <td><%=dt.getCauHinh()%></td>
    <td><%=ncc.getTenNcc()%></td>
    <td><img src="uploads/<%= dt.getHinhAnh() %>" width="100"></td>
  </tr>

  <%
      }
    }
  %>

</table>
</body>
</html>
