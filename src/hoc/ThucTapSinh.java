package hoc;
import java.util.Scanner;
public class ThucTapSinh extends NhanVien{ 
    private int soGioLamViec;
    public ThucTapSinh(String maNV, String hoTen, double luongCoBan, int soGioLamViec){
        super(maNV, hoTen, luongCoBan);
        this.soGioLamViec = soGioLamViec;
    }
    public double tinhLuong() {
        return luongCoBan * soGioLamViec; // Tính theo giờ làm việc
    }
    public void chamCong() {
        System.out.println("Thuc tap sinh cham cong khac");
    }
    public void nhap() {
        super.nhap(); 
        Scanner sc = new Scanner(System.in);
        System.out.print("So gio lam viec: ");
        soGioLamViec = sc.nextInt();
    }
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("So gio lam viec: " + soGioLamViec);
    }
}
