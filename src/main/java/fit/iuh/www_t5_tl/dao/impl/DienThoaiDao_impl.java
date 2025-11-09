package fit.iuh.www_t5_tl.dao.impl;

import fit.iuh.www_t5_tl.dao.DienThhoaiDao;
import fit.iuh.www_t5_tl.model.DienThoai;
import fit.iuh.www_t5_tl.model.NhaCungCap;
import fit.iuh.www_t5_tl.untils.JDBCConect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DienThoaiDao_impl implements DienThhoaiDao {
    @Override
    public List<DienThoai> getAllDienThoai() {
        List<DienThoai> list = new ArrayList<DienThoai>();
        String sql = "select * from dienthoai";
       try(Connection con = JDBCConect.getConnection();
           PreparedStatement ps =con.prepareStatement(sql);
           ResultSet rs = ps.executeQuery()

       ){
           while(rs.next()){
               //int maDt, String tenDT, String nss, String cauHinh, int mancc, String hinhAnh

               DienThoai d = new DienThoai(
                       rs.getInt("madt"),
                       rs.getString("tendt"),
                       rs.getInt("namsanxuat"),
                       rs.getString("cauhinh"),
                       rs.getInt("mancc"),
                       rs.getString("hinhanh")
               );
               list.add(d);
           }


       } catch (Exception e) {
           throw new RuntimeException(e);
       }
        return list;

    }

    @Override
    public List<DienThoai> getAllByNCC(int id) {
        List<DienThoai> list = new ArrayList<DienThoai>();
        String sql = "select * from dienthoai where mancc=?";
        try(Connection con = JDBCConect.getConnection();
            PreparedStatement ps =con.prepareStatement(sql);


        ){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                //int maDt, String tenDT, String nss, String cauHinh, int mancc, String hinhAnh

                DienThoai d = new DienThoai(
                        rs.getInt("madt"),
                        rs.getString("tendt"),
                        rs.getInt("namsanxuat"),
                        rs.getString("cauhinh"),
                        rs.getInt("mancc"),
                        rs.getString("hinhanh")
                );
                list.add(d);
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public List<DienThoai> getAllByNCCName(String name) {
        List<DienThoai> list = new ArrayList<DienThoai>();

        String sql = "SELECT dt.*\n" +
                "FROM dienthoai dt\n" +
                "JOIN nhacungcap ncc ON dt.mancc = ncc.mancc\n" +
                "WHERE ncc.tenncc = ?";
        try(Connection con = JDBCConect.getConnection();
            PreparedStatement ps =con.prepareStatement(sql);


        ){
            ps.setString(1,name);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                //int maDt, String tenDT, String nss, String cauHinh, int mancc, String hinhAnh

                DienThoai d = new DienThoai(
                        rs.getInt("madt"),
                        rs.getString("tendt"),
                        rs.getInt("namsanxuat"),
                        rs.getString("cauhinh"),
                        rs.getInt("mancc"),
                        rs.getString("hinhanh")
                );
                list.add(d);
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public boolean addDienThoai(DienThoai dienThoai) {
        String sql="insert into dienthoai(tendt, namsanxuat, cauhinh, mancc, hinhanh) values(?,?,?,?,?)";
        try(Connection con = JDBCConect.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,dienThoai.getTenDT());
            ps.setInt(2,dienThoai.getNss());
            ps.setString(3,dienThoai.getCauHinh());
            ps.setInt(4,dienThoai.getMancc());
            ps.setString(5,dienThoai.getHinhAnh());
            return ps.executeUpdate()>0;

        }
        catch(Exception e){
          e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateDienThoai(DienThoai dienThoai) {
        String sql="update dienthoai set tendt=? , namsanxuat=? ,cauhinh=? ,mancc=? ,hinhanh=? where madt=?";
        try(Connection con =JDBCConect.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,dienThoai.getTenDT());
            ps.setInt(2,dienThoai.getNss());
            ps.setString(3,dienThoai.getCauHinh());
            ps.setInt(4,dienThoai.getMancc());
            ps.setString(5,dienThoai.getHinhAnh());
            ps.setInt(6,dienThoai.getMaDt());
            return ps.executeUpdate()>0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean deleteDienThoai(int madienThoai) {
        String sql="delete from dienthoai where madt=?";
        try(Connection con = JDBCConect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,madienThoai);
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public NhaCungCap getNhaCungCap(int id) {
        String sql="select * from nhacungcap where mancc=?";
        NhaCungCap ncc=null;
        try(Connection con = JDBCConect.getConnection() ;
            PreparedStatement ps= con.prepareStatement(sql);

        ){
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                ncc = new NhaCungCap(
                        rs.getInt("mancc"),
                        rs.getString("tenncc"),
                        rs.getString("diachi"),
                        rs.getString("sdt")

                );
            }


        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
        return ncc;
    }

    @Override
    public DienThoai getDienThoai(int id) {
        String sql="select * from dienthoai where madt=?";
        DienThoai d=null;
        try(Connection con =JDBCConect.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                 d= new DienThoai(
                        rs.getInt("madt"),
                        rs.getString("tendt"),
                        rs.getInt("namsanxuat"),
                        rs.getString("cauhinh"),
                        rs.getInt("mancc"),
                        rs.getString("hinhanh")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return d;
    }


}
