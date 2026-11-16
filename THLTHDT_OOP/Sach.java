import java.time.Year;
public class Sach {
    // Yeu cau 1: Khai bao cac thuoc tinh private
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    // Yeu cau 4: Constructor co day du tham so
    public Sach(String maSach, String tieuDe, String tacGia,
                int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
    }

    // Yeu cau 2: Getter va Setter

    // Getter maSach
    public String getMaSach() {
        return maSach;
    }

    // Setter maSach
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    // Getter tieuDe
    public String getTieuDe() {
        return tieuDe;
    }

    // Setter tieuDe
    public void setTieuDe(String tieuDe) {
        this.tieuDe = tieuDe;
    }

    // Getter tacGia
    public String getTacGia() {
        return tacGia;
    }

    // Setter tacGia
    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    // Getter namXuatBan
    public int getNamXuatBan() {
        return namXuatBan;
    }

    // Yeu cau 3: Setter namXuatBan
    public void setNamXuatBan(int namXuatBan) {
        int currentYear = Year.now().getValue();

        if (namXuatBan > 0 && namXuatBan <= currentYear) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("Nam xuat ban khong hop le!");
        }
    }

    // Getter soLuong
    public int getSoLuong() {
        return soLuong;
    }

    // Setter soLuong
    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("So luong khong duoc am!");
        }
    }

    // Hien thi thong tin sach
    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("So luong: " + soLuong);
        System.out.println("--------------------------");
    }
}
