package Check_Age;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        System.out.println("Chuong trinh kiem tra tuoi vao lop 10");

        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap tuoi cua hoc sinh: ");
        int age = sc.nextInt();

        if (age < 16) {
            System.out.println("Hoc sinh nay khong du tuoi nhap hoc lop 10");
        }
        else {
            System.out.println("Hoc sinh nay du tuoi hoc lop 10");
        }
    }
}
