package fit.iuh.www_t5_tl.model;

public class DienThoai {
  private int maDt;
  private String tenDT;
  private int nss;
  private String cauHinh;
  private int mancc;
  private String hinhAnh;

  public int getMaDt() {
    return maDt;
  }

  public void setMaDt(int maDt) {
    this.maDt = maDt;
  }

  public String getTenDT() {
    return tenDT;
  }

  public void setTenDT(String tenDT) {
    this.tenDT = tenDT;
  }

  public int getNss() {
    return nss;
  }

  public void setNss(int nss) {
    this.nss = nss;
  }

  public int getMancc() {
    return mancc;
  }

  public void setMancc(int mancc) {
    this.mancc = mancc;
  }

  public String getHinhAnh() {
    return hinhAnh;
  }

  public void setHinhAnh(String hinhAnh) {
    this.hinhAnh = hinhAnh;
  }

  public String getCauHinh() {
    return cauHinh;
  }

  public void setCauHinh(String cauHinh) {
    this.cauHinh = cauHinh;
  }

  public DienThoai(int maDt, String tenDT, int nss, String cauHinh, int mancc, String hinhAnh) {
    this.maDt = maDt;
    this.tenDT = tenDT;
    this.nss = nss;
    this.cauHinh = cauHinh;
    this.mancc = mancc;
    this.hinhAnh = hinhAnh;
  }

  public DienThoai() {
  }

}
