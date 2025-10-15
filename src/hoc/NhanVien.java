package hoc;
import java.util.Scanner;
public abstract class NhanVien {
    protected String maNV;
    protected String hoTen;
    protected double luongCoBan;
    public NhanVien(){
    }
    public NhanVien(String maNV, String hoTen, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        this.luongCoBan = luongCoBan;
    }
    public abstract double tinhLuong();
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("MaNV: ");
        maNV = sc.nextLine();
        System.out.print("Ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Luong co ban: ");
        luongCoBan = sc.nextDouble();
    }
    public void hienThiThongTin() {
        System.out.print("MaNV: " + maNV + ", Ho ten: " + hoTen + ", Luong co ban: " + luongCoBan);
    }
}
