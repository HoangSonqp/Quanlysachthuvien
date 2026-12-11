import java.time.LocalDate;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, LocalDate ngayNhap,
                        double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }
     @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }
     @Override
    public void hienThiThongTin() {
        System.out.println("===== SACH THAM KHAO =====");
        super.hienThiThongTin();
        System.out.println("Thue: " + thue);
        System.out.println("--------------------------");
    }
}
