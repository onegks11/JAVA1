public class Output {

    public static void display(String[][][] grade, int[][][] score, int[][][] result) {
        for(int i = 0; i<grade.length; i++){
            line('*', 40);
            System.out.println("학번\t 이름\t 국어\t 영어\t 수학\t 총합\t학급등수\t학년등수");
            line('*', 40);
            for(int j = 0; j<grade[i].length; j++){
                System.out.printf("%4s %3s %3d %3d %3d %3d %3d %3d\n",
                        grade[i][j][Macro.Student.id.ordinal()],
                        grade[i][j][Macro.Student.name.ordinal()],
                        score[i][j][Macro.Subject.Kor.ordinal()],
                        score[i][j][Macro.Subject.Eng.ordinal()],
                        score[i][j][Macro.Subject.Math.ordinal()],
                        result[i][j][Macro.Item.Sum.ordinal()],
                        result[i][j][Macro.Item.ClassRank.ordinal()],
                        result[i][j][Macro.Item.GradeRank.ordinal()]);
            }
        }
        System.out.println();
    }

    private static   void line(char ch, int count){
        for(int i =0; i<count; i++){
            System.out.print(ch);
        }
        System.out.println();
    }
}
