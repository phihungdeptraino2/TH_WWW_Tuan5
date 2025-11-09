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
import java.util.List;
@WebServlet("/quanly")
public class QuanLyFormServlet extends HttpServlet {
    DienThhoaiDao dienThoaiDao=new DienThoaiDao_impl();
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<DienThoai> ds = dienThoaiDao.getAllDienThoai();
        request.setAttribute("list", ds);

        request.getRequestDispatcher("QuanLyForm.jsp").forward(request, response);
    }
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        String madtstr=request.getParameter("madt");
//        int madt=Integer.parseInt(madtstr);
//        dienThoaiDao.deleteDienThoai(madt);
//        response.sendRedirect("quanly");
//
//    }
//
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String madtstr=request.getParameter("madt");
    int madt=Integer.parseInt(madtstr);
    DienThoai d=dienThoaiDao.getDienThoai(
            madt);
    request.setAttribute("dienthoai",d);

    request.getRequestDispatcher("QuanLyFormCapNhat.jsp").forward(request, response);
}

}
