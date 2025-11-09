package fit.iuh.www_t5_tl.servlet;

import fit.iuh.www_t5_tl.dao.DienThhoaiDao;
import fit.iuh.www_t5_tl.dao.impl.DienThoaiDao_impl;
import fit.iuh.www_t5_tl.model.DienThoai;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/danhsach")
public class DanhSachDienThoaiServlet extends HttpServlet {
  private DienThhoaiDao dienThhoaiDao=new DienThoaiDao_impl();
  protected  void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      List<DienThoai> list=dienThhoaiDao.getAllDienThoai();
      System.out.println("Đã lấy được danh sách? " + (list != null));
      System.out.println("Số lượng điện thoại lấy được: " + list.size());
      req.setAttribute("list",list);
      RequestDispatcher rd=req.getRequestDispatcher("DanhSachDTFull.jsp");
      rd.forward(req, resp);
  }

}
