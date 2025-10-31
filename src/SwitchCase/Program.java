package SwitchCase;

public class Program {
    public static void main(String[] args) {

//        int age = 20;
//
//        switch (age) {
//            case 14:
//                System.out.println("Tuoi cua ban con qua nho");
//                break;
//            case 15:
//                System.out.println("Ban du tuoi hoc lop 9");
//                break;
//            case 16:
//                System.out.println("Ban da du tuoi truong thanh");
//                break;
//            default:
//                System.out.println("Tuoi cua ban khong thuoc doi tuong xet duyet");
//        }
        String fullName = "Quynh";

        switch (fullName) {
            case "Quynh":
                System.out.println("Xin chao Quynh");
                break;
            case "My":
                System.out.println("Xin chao My");
                break;
            default:
                System.out.println("Ban khong co trong danh sach");
        }
    }
}
