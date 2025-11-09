<%@ page import="fit.iuh.www_t5_tl.model.DienThoai" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 10/25/2025
  Time: 1:04 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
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
<%--    <td> <form action="quanly"  method="post" >--%>
<%--      <input type="hidden" name="action" value="delete">--%>
<%--      <input type="hidden" name="madt" value="<%=dt.getMaDt()%>">--%>
<%--      <button type="submit" onclick="return confirm('ban co muon xoa') ">--%>
<%--        Xóa--%>
<%--      </button>--%>


<%--    </form></td>--%>

    <td> <form action="quanly"  method="post" >
      <input type="hidden" name="action" value="capnhat">
      <input type="hidden" name="madt" value="<%=dt.getMaDt()%>">
      <button type="submit">
        CapNhat
      </button>


    </form></td>

  </tr>

  <%
      }
    }
  %>

</table>
</body>
</html>
