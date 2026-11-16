
public class Sach {
    private String maSach;
    private String tieude;
    private String tacGia;
    private int namXuatBan;
    private int soLuong;

    // Constructor
    public Sach(String maSach, String tieude, String tacGia,
                int namXuatBan, int soLuong) {
        this.maSach = maSach;
        this.tieude = tieude;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.soLuong = soLuong;
    }

    // Hien thi sach
    public void hienthithongtin() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tieude);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("So luong: " + soLuong);
        System.out.println("----------------------------");
    }

    // Getter
    public String getmaSach() {
        return maSach;
    }

    public String gettieude() {
        return tieude;
    }

    public String gettacGia() {
        return tacGia;
    }

    public int getnamXuatBan() {
        return namXuatBan;
    }

    public int getsoLuong() {
        return soLuong;
    }

    // Setter
    public void setmaSach(String maSach) {
        this.maSach = maSach;
    }

    public void settieude(String tieude) {
        this.tieude = tieude;
    }

    public void settacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public void setnamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public void setsoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
}
