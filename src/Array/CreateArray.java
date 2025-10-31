package Array;

public class CreateArray {
    public static void main(String[] args) {
        int[] arrNumber = new int[5];

        System.out.println("Length: " + arrNumber.length);

//        int firstNum = arrNumber[0];
//        System.out.println("FirstNum: " + firstNum);
//
//        int secondNum = arrNumber[1];
//        System.out.println("SecondNum: " + secondNum);

        arrNumber[0] = 10;
        arrNumber[1] = 9;

        int firstNum = arrNumber[0];
        System.out.println("FirstNum: " + firstNum);

        int secondNum = arrNumber[1];
        System.out.println("SecondNum: " + secondNum);
    }
}
