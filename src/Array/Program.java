package Array;

public class Program {
    public static void main(String[] args) {
        //index           0  1  2
        int[] arrScore = {8, 9, 10};
        System.out.println(arrScore);
        int score1 = arrScore[0];
        System.out.println("Score1: " + score1);

        int score2 = arrScore[1];
        System.out.println("Score2: " + score2);

        int score3 = arrScore[2];
        System.out.println("Score3: " + score3);

        int length = arrScore.length;
        System.out.println("Length: " + length);

        int total = 0;
        for (int i = 0; i < arrScore.length ; i++) {
            System.out.println("Value: " + arrScore[i]);
            total = total + arrScore[i];
        }
        System.out.println("Total: " + total);
    }
}
