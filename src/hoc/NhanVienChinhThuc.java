package hoc;
public class NhanVienChinhThuc extends NhanVien implements IChamCong{
    public NhanVienChinhThuc(String maNV, String hoTen, double luongCoBan) {
        super(maNV, hoTen, luongCoBan);
    }
    public double tinhLuong() {
        return luongCoBan; 
    }
    public void chamCong() {
        System.out.println("Nhan vien chinh thuc điem danh bang van tay.");
    }
}
