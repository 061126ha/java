package hoc;
public class Magazine extends Document {
    private int month;
    public Magazine(){
        super();
    }
    public Magazine (String id, String title, String publisher, int year, int month) {
        super(id, title, publisher, year);
        this.month = month;
    }
    public int getMonth() {
        return month;
    }
    public void setMonth(int month) {
        this.month = month;
    }
    public void Nhap() {
        super.Nhap();
        month =  Check.inputInt1("Tháng ph: ", 1, 12);
    }
    public void Xuat() {
        super.Xuat();
        System.out.print(", Thang phat hanh: " + month);
    }
}
