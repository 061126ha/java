package hoc;
public class Book extends Document {
    private String author;
    private int numberofpage;
    public Book(){
        super();
    }
    public Book(String id, String title, String publisher, int year, String author, int numberofpage){
        super(id, title, publisher, year);
        this.author = author;
        this.numberofpage = numberofpage;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public int getNumberofpage() {
        return numberofpage;
    }
    public void setNumberofpage(int numberofpage) {
        this.numberofpage = numberofpage;
    }
    public void Nhap() {
        super.Nhap();
        author = Check.inputString("Tac gia: ");
        numberofpage = Check.inputInt("So trang: ");
    }
    public void Xuat() {
        super.Xuat();
        System.out.print("Tac gia: " + author + ", So trang: " + numberofpage);
    }
} 