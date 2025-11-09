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

@WebServlet("/danhsachncc")
//public class DanhSachTheoNCCServlet extends HttpServlet {
//    private DienThhoaiDao dienThoaiDao=new DienThoaiDao_impl();
//    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//      String manccstr=request.getParameter("mancc");
//        int mancc = (manccstr != null && !manccstr.isEmpty()) ? Integer.parseInt(manccstr) : 0;
//        List<DienThoai> list =dienThoaiDao.getAllByNCC(mancc);
//        request.setAttribute("list", list);
//        request.getRequestDispatcher("danhsachncc.jsp").forward(request, response);
//
//    }
//}
public class DanhSachTheoNCCServlet extends HttpServlet {
    private DienThhoaiDao dienThoaiDao=new DienThoaiDao_impl();
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tennccstr=request.getParameter("tenncc");

        List<DienThoai> list =dienThoaiDao.getAllByNCCName(tennccstr);
        request.setAttribute("list", list);
        request.getRequestDispatcher("danhsachncc.jsp").forward(request, response);

    }
}
