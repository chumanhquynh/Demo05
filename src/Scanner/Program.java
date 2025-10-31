package Scanner;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
        String fullName = "";
        System.out.println("nhap fullname: ");
        fullName = sc.nextLine();
        System.out.println("FullName: " + fullName);

        System.out.println("nhap num1: ");
        int num1 = sc.nextInt();
        System.out.println("num1: " + num1);

        System.out.println("nhap diem: ");
        double Score = sc.nextDouble();
        System.out.println("Score: " + Score);
    }
}
