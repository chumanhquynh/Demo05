package Array;

public class arrayString {
    public static void main(String[] args) {
        //index
        String[] arrFullName = {"Quynh", "My", "Diep"};

        String fullName2 = arrFullName[1];
        System.out.println(fullName2);

        for (int i = 0; i < arrFullName.length; i++) {
            System.out.println("Value: " + arrFullName[i]);
        }
        //lay nhung nguoi chua chu h
        System.out.println("Nhung nguoi ten co chu h");
        for (int i = 0; i < arrFullName.length; i++) {
            if (arrFullName[i].contains("h")) {
                System.out.println("Value: " + arrFullName[i]);
            }
        }
    }
}
