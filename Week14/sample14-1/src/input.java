import java.io.IOException;
import java.util.Scanner;

public class input {

    public static void readData(int classRoom, String[][] students, int[][] data) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.printf(">>%d반 성적 입력<<\n",classRoom);
        for(int i =0; i< students.length; i++){
            int j = Macro.Subject.Kor.ordinal();
            while (j <= Macro.Subject.Math.ordinal()){
                System.out.printf("%s학생의 %s과목 성적 입력 : ",
                        students[i][Macro.Student.name.ordinal()], Macro.Subject.values()[j].getName());
                data[i][Macro.Subject.values()[j].ordinal()] = scanner.nextInt();

                if(data[i][Macro.Subject.values()[j].ordinal()] >= 0 &&
                        data[i][Macro.Subject.values()[j].ordinal()] <= 100) {
                    j++;
                }

                else{
                    System.err.println("Error");
                    System.in.read();
                }

            }
            System.out.println();
        }

    }
}
