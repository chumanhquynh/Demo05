package vongLapFor;

public class test {
    public static void main(String[] args) {
        System.out.println("Chuong trinh tinh so chan");
        System.out.println(" va chia het cho 3");
        System.out.println(" trong khoang 1 - 1000");

        //cach1
//        for (int i = 0; i <= 1000 ; i++) {
//            if (i % 6 == 0) {
//                System.out.println("Value: " + i);
//            }
//        }
        //cach2
        for (int i = 0; i <=1000 ; i++) {
            if (i % 2 == 0) {
                if (i % 3 == 0) {
                    System.out.println("Value: " + i);
                }
            }
        }

    }
}
