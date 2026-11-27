import java.io.IOException;
import java.util.Scanner;

public class input {
    public static int readData() throws IOException {
        Scanner input  = new Scanner(System.in);
        int radius;
        while (true) {
            System.out.print("원의 반지름 입력: ");
            radius = input.nextInt();
            if(radius>0){
                break;
            }
            else {
                System.err.print("Error");
                System.in.read();
            }
        }

        return radius;
    }
}
