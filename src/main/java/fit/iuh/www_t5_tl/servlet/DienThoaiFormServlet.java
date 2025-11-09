package fit.iuh.www_t5_tl.servlet;

import fit.iuh.www_t5_tl.dao.DienThhoaiDao;
import fit.iuh.www_t5_tl.dao.impl.DienThoaiDao_impl;
import fit.iuh.www_t5_tl.model.DienThoai;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
@WebServlet("/them")
@MultipartConfig
public class DienThoaiFormServlet extends HttpServlet {
    private DienThhoaiDao dienThoaiDao =new DienThoaiDao_impl();
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("DienThoaiForm.jsp").forward(request, response);
    }
//int maDt, String tenDT, int nss, String cauHinh, int mancc, String hinhAnh
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tenDT = request.getParameter("tenDt");
        int nss = Integer.parseInt(request.getParameter("nss"));
        String cauHinh = request.getParameter("cauHinh");
        int mancc = Integer.parseInt(request.getParameter("mancc"));
        Part filePart = request.getPart("hinhAnh");
        String fileName = filePart.getSubmittedFileName();
        String uploadPath = getServletContext().getRealPath("") + "uploads" + File.separator;
        new File(uploadPath).mkdirs();
        filePart.write(uploadPath + fileName);

        DienThoai dt=new DienThoai(1,tenDT, nss, cauHinh, mancc, fileName);
       dienThoaiDao.addDienThoai(dt);
       response.sendRedirect("danhsach");
    }
}
