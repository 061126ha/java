package hoc;
public class Document {
    private String id;
    private String title;
    private String publisher;
    private int year;
    public Document() {
    }
    public Document(String id, String title, String publisher, int year) {
        this.id = id;
        this.title = title;
        this.publisher = publisher;
        this.year = year;
    }
    public String getId() {
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public void Nhap(){
        id = Check.inputString("Id: ");
        title = Check.inputString("Tieu de: ");
        publisher = Check.inputString("NXB: ");
        year = Check.inputInt("Nam: ");
    }
    public void Xuat() {
         System.out.print("ID: " + id + ", Tieu de: " + title + ", NXB: " + publisher + ", Nam XB: " + year);
    }
}
