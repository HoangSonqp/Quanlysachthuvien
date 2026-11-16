import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {

        // Tao danh sach sach bang ArrayList
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Tao cac doi tuong Sach
        Sach sach1 = new Sach("S01", "Lap trinh Java", "Son", 2022, 10);

        Sach sach2 = new Sach("S02", "Co so du lieu", "Tran", 2023, 15);

        Sach sach3 = new Sach("S03", "OOP", "Le", 2024, 20);

        // Them sach vao danh sach
        danhSachSach.add(sach1);
        danhSachSach.add(sach2);
        danhSachSach.add(sach3);

        // Hien thi danh sach sach
        System.out.println("===== DANH SACH SACH =====");

        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }

        // Them mot cuon sach moi
        Sach sach4 = new Sach("S04", "Lap trinh Python",
                "Pham Van D", 2025, 12);

        danhSachSach.add(sach4);

        // Hien thi danh sach sau khi them
        System.out.println("===== DANH SACH SAU KHI THEM =====");

        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }

        // Xoa sach co ma S02
        danhSachSach.removeIf(sach ->
                sach.getMaSach().equals("S02"));

        // Hien thi danh sach sau khi xoa
        System.out.println("===== DANH SACH SAU KHI XOA =====");

        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }

        // Kiem tra nam xuat ban
        System.out.println("===== KIEM TRA NAM XUAT BAN =====");

        sach1.setNamXuatBan(2030); // Nam khong hop le
        sach1.setNamXuatBan(2021); // Nam hop le

        // Kiem tra so luong
        System.out.println("===== KIEM TRA SO LUONG =====");

        sach1.setSoLuong(-5); // So luong khong hop le
        sach1.setSoLuong(25); // So luong hop le

        // Hien thi thong tin sau khi kiem tra
        System.out.println("===== DANH SACH SAU KHI KIEM TRA =====");

        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }
    }
}
