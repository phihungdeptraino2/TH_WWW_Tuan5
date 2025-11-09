package fit.iuh.www_t5_tl.model;
//MANCC, TENNHACC, DIACHI, SODIENTHOAI
public class NhaCungCap {
    private int mancc;

    private String tenNcc;

    private String diaChi;
    private String sdt;

    public int getMancc() {
        return mancc;
    }

    public void setMancc(int mancc) {
        this.mancc = mancc;
    }

    public String getTenNcc() {
        return tenNcc;
    }

    public void setTenNcc(String tenNcc) {
        this.tenNcc = tenNcc;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public NhaCungCap(int mancc, String tenNcc, String diaChi, String sdt) {
        this.mancc = mancc;
        this.tenNcc = tenNcc;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    public NhaCungCap() {
    }
}
