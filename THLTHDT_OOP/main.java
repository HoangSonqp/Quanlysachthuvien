import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Sach> danhSachSach = new ArrayList<>();

        DateTimeFormatter dinhDang =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Nhap so luong sach
        System.out.print("Nhap so luong sach: ");
        int n = Integer.parseInt(sc.nextLine());

        // Nhap danh sach sach
        for (int i = 0; i < n; i++) {

            System.out.println("\n===== NHAP SACH THU " + (i + 1) + " =====");

            System.out.println("1. Sach giao khoa");
            System.out.println("2. Sach tham khao");
            System.out.print("Chon loai sach: ");
            int loai = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap ma sach: ");
            String maSach = sc.nextLine();

            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            LocalDate ngayNhap =
                    LocalDate.parse(sc.nextLine(), dinhDang);

            System.out.print("Nhap don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());

            System.out.print("Nhap so luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            if (loai == 1) {

                System.out.print("Nhap tinh trang (moi/cu): ");
                String tinhTrang = sc.nextLine();

                SachGiaoKhoa sgk = new SachGiaoKhoa(
                        maSach, ngayNhap, donGia,
                        soLuong, nhaXuatBan, tinhTrang
                );

                danhSachSach.add(sgk);

            } else if (loai == 2) {

                System.out.print("Nhap thue: ");
                double thue = Double.parseDouble(sc.nextLine());

                SachThamKhao stk = new SachThamKhao(
                        maSach, ngayNhap, donGia,
                        soLuong, nhaXuatBan, thue
                );

                danhSachSach.add(stk);

            } else {
                System.out.println("Loai sach khong hop le!");
            }
        }

        // Xuat danh sach sach
        System.out.println("\n===== DANH SACH CAC LOAI SACH =====");

        for (Sach sach : danhSachSach) {
            sach.hienThiThongTin();
        }

       /*  // Tinh tong thanh tien tung loai
        double tongSachGiaoKhoa = 0;
        double tongSachThamKhao = 0;

        // Tinh trung binh don gia sach tham khao
        double tongDonGiaThamKhao = 0;
        int demSachThamKhao = 0;

        // Tim sach giao khoa cua nha xuat ban X
        System.out.println("\n===== SACH GIAO KHOA CUA NHA XUAT BAN X =====");

        boolean timThay = false;

        for (Sach sach : danhSachSach) {

            if (sach instanceof SachGiaoKhoa) {

                tongSachGiaoKhoa += sach.tinhThanhTien();

                if (sach.getNhaXuatBan().equalsIgnoreCase("X")) {
                    sach.hienThiThongTin();
                    timThay = true;
                }

            } else if (sach instanceof SachThamKhao) {

                tongSachThamKhao += sach.tinhThanhTien();

                tongDonGiaThamKhao += sach.getDonGia();
                demSachThamKhao++;
            }
        }
        
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB X!");
        }
        */  // đóng lại để làm yc 3
        // TỔNG TIỀN CÁC LOẠI SÁCH
        double Tongtien=0;
        for(Sach s : danhSachSach) {
            System.out.print("ma sach: " +s.getMaSach());
            double thanhTien = s.tinhThanhTien();
            System.out.print("Thanh tien: " +thanhTien);
            Tongtien += thanhTien;
        }
        // xuất tổng tiền
        System.out.print("----------------");
        System.out.print("Tong tien: " + Tongtien);
       /*  // Xuat tong thanh tien
        System.out.println("\n===== TONG THANH TIEN =====");

        System.out.println("Tong tien sach giao khoa: "
                + tongSachGiaoKhoa);

        System.out.println("Tong tien sach tham khao: "
                + tongSachThamKhao);

        // Tinh trung binh cong don gia sach tham khao
        System.out.println("\n===== TRUNG BINH DON GIA SACH THAM KHAO =====");

        if (demSachThamKhao > 0) {
            double trungBinh = tongDonGiaThamKhao / demSachThamKhao;

            System.out.println("Trung binh don gia: " + trungBinh);
        } else {
            System.out.println("Khong co sach tham khao!");
        }
        */ //đóng lại

        sc.close();
    }
}
