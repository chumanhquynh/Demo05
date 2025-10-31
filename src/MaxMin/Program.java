package MaxMin;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap num1: ");
        int num1 = sc.nextInt();
        System.out.println("Nhap num2: ");
        int num2 = sc.nextInt();
        System.out.println("Nhap num3: ");
        int num3 = sc.nextInt();

        System.out.println("num1: " + num1);
        System.out.println("num2: " + num2);
        System.out.println("num3: " + num3);

        if (num1 >= num2 && num1 >= num3) {
            System.out.println("Gia tri Max la: " + num1);
        }
        else if (num2 >= num1 && num2 >=num3) {
            System.out.println("Gia trij Max la: " + num2);
        }
        else {
            System.out.println("Gia tri Max la: " + num3);
        }
    }
}
