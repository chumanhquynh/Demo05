package Array;
import java.util.Scanner;

public class InputArray {
    public static void main(String[] args) {
        System.out.println("Chuong trinh nhap gia tri cho mang");
        Scanner sc = new Scanner(System.in);

        int[] arrNumber = new int[10];
        for (int i = 0; i < arrNumber.length; i++) {
            System.out.println(arrNumber[i]);
        }

        //c1: nhap tung phan tu
//        System.out.println("nhap cho phan tu co index la 3: ");
//        arrNumber[3] = sc.nextInt();
//        for (int i = 0; i < arrNumber.length; i++) {
//            System.out.println("Value: " + arrNumber[i]);
//        }
//
//        System.out.println("nhap cho phan tu co index la 1: ");
//        arrNumber[1] = sc.nextInt();
//        for (int i = 0; i < arrNumber.length; i++) {
//            System.out.println("Value: " + arrNumber[i]);
//        }

        //c2: nhap gia tri cho ca mang
        for (int i = 0; i < arrNumber.length; i++) {
            System.out.println("Nhap phan tu thu " + i);
            arrNumber[i] = sc.nextInt();
        }

        System.out.println("Ket qua: ");
        for (int i = 0; i < arrNumber.length; i++) {
            System.out.println("Value: " + arrNumber[i]);
        }
    }
}
