package Star;

public class Program {
    public static void main(String[] args) {
        System.out.println("Chuong trinh ve hinh");
        String a = "*";

        for (int i = 0; i < 4; i++) {
            System.out.println(a);
            a = a + "  *";
        }
    }
}
