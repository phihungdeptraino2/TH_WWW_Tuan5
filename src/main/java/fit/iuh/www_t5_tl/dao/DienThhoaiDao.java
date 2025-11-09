package fit.iuh.www_t5_tl.dao;

import fit.iuh.www_t5_tl.model.DienThoai;
import fit.iuh.www_t5_tl.model.NhaCungCap;

import java.util.List;

public interface DienThhoaiDao {
  List<DienThoai>  getAllDienThoai();
  List<DienThoai>  getAllByNCC(int id);
  List<DienThoai>  getAllByNCCName(String name);
boolean addDienThoai(DienThoai dienThoai);
boolean updateDienThoai(DienThoai dienThoai);
boolean deleteDienThoai(int madienThoai);
NhaCungCap getNhaCungCap(int id);
DienThoai getDienThoai(int id);
}
