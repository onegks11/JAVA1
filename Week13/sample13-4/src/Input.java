import java.io.IOException;
import java.util.Scanner;

public class Input {
    public static int[] readData(int length) throws IOException {
        Scanner input  = new Scanner(System.in);
        int[] score = new int[length];

        int i = 0;
        while (i<length) {
            System.out.printf("%s의 성적 입력: ",Subject.values()[i]);
            score[i] = input.nextInt();
            if(score[i]>=0 && score[i]<=100){
                i++;
            }
            else {
                System.err.print("Error");
                System.in.read();
            }
        }

        return score;
    }

}
