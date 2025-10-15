package hoc;
public class Main {
    public static void main(String[] args) {
        NhanVienChinhThuc nv = new NhanVienChinhThuc("NV001", "Nguyen Van A", 12000000);
        nv.nhap();
        ThucTapSinh tts = new ThucTapSinh("TTS01", "/Phan Thivi B", 30000, 80);
        tts.nhap();
        System.out.println("Nhan vien chinh thuc ===");
        nv.hienThiThongTin();
        nv.chamCong();
        System.out.println("Luong: " + nv.tinhLuong() + " VND");

        System.out.println("Thuc tap sinh");
        tts.hienThiThongTin();
        tts.chamCong();
        System.out.println("Luong: " + tts.tinhLuong() + " VND");
    }
}
