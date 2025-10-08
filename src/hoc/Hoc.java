package hoc;
public class Hoc {
    public static void main(String[] args) {
        Document[] documents = new Document[100];
        int n = 0; 
        while (true) {
            System.out.println("QUAN LY TAI LIEU");
            System.out.println("1. Nhap sach ");
            System.out.println("2. Nhap tap chi");
            System.out.println("3. Hien thi danh sach tai lieu");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int choice = Check.inputInt1("Chon: ", 0, 3);
            if(choice == 1){
               Book b = new Book();
               b.Nhap();
               documents[n] = b;
               n++;
            }else if (choice == 2) {
                Magazine m = new Magazine();
                m.Nhap();
                documents[n] = m ;
                n++;
            }else if (choice == 3) {
                if (n == 0) {
                    System.out.print("Khong co");
                }else {
                    for (int i = 0; i < n; i++) {
                        documents[i].Xuat();
                        System.out.print();
                    }
                }
            }else if (choice == 0) {
                System.out.print("Thoat");
                break;
            }else{
                System.out.print("Nhap lai");
            }
        }
    }
}