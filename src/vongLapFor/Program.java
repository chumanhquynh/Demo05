package vongLapFor;

public class Program {
    public static void main(String[] args) {
//        for (int i =1; i <100; i++) {
//            System.out.println("Value: " + i);
//        }
        //in ra cac so chan tu 0 -> 14
//        for (int i =0; i <15; i++) {
//            if (i % 3 == 0) {
//                System.out.println("Value: " + i);
//            }
//        }
        //tong cac so chia het cho 6 tu 0 - 100
        int total = 0;
        for (int i = 0; i <=100; i++) {
            if (i % 6 == 0) {
//                System.out.println("Value: " + i);
                total += i;
            }
        }
        System.out.println("Total: " + total);
    }
}
