package fit.iuh.www_t5_tl.servlet;

import fit.iuh.www_t5_tl.dao.DienThhoaiDao;
import fit.iuh.www_t5_tl.dao.impl.DienThoaiDao_impl;
import fit.iuh.www_t5_tl.model.DienThoai;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@WebServlet("/sua")
public class QuanLyFromSuaServlet extends HttpServlet {
    DienThhoaiDao dienThhoaiDao=new DienThoaiDao_impl();
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
     int madienThoai=Integer.parseInt(request.getParameter("maDt"));
     String tenDT=request.getParameter("tenDt");
     int  nss=Integer.parseInt(request.getParameter("nss").trim());
     String cauhinh=request.getParameter("cauHinh");
     int mncc=Integer.parseInt(request.getParameter("mancc"));
     String hinh=request.getParameter("hinhAnh");
        DienThoai d=new DienThoai(madienThoai,tenDT,nss,cauhinh,mncc,hinh);
        dienThhoaiDao.updateDienThoai(d);
        response.sendRedirect("quanly");
    }
}
