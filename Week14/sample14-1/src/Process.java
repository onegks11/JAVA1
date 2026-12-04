public class Process {
    public static void total(int[][][] score, int[][][] result) {
        for(int i = 0; i<score.length; i++){
            for(int j = 0; j<score[i].length; j++){
               for(int k = Macro.Subject.Kor.ordinal(); k<=Macro.Subject.Math.ordinal(); k++){
                   result[i][j][Macro.Item.Sum.ordinal()] += score[i][j][k];
               }
            }
        }
    }

    public static void classRanking(String[][][] grade, int[][][] score, int[][][] result) {
        for(int i =0; i<score.length; i++){
            for(int j = 0; j<score[i].length; j++){
                for(int k=0; k < score[i].length-1; k++){
                    if(result[i][j][Macro.Item.Sum.ordinal()] >
                    result[i][k][Macro.Item.Sum.ordinal()]){
                        String[] temp = grade[i][k];
                        grade[i][k] = grade[i][j];
                        grade[i][j] = temp;

                        int[] Stemp = score[i][k];
                        score[i][k] = score[i][j];
                        score[i][j] = Stemp;

                        int[] Rtemp = result[i][k];
                        result[i][k] = result[i][j];
                        result[i][j] = Rtemp;
                    }
                }
            }
        }

        for(int i =0; i<grade.length; i++){
            for(int j = 0; j<grade[i].length; j++){
                result[i][j][Macro.Item.ClassRank.ordinal()] = j+1;
            }
        }

        for(int i =0; i<grade.length; i++){
            for(int j = 0; j<grade[i].length-1; j++){
                if(result[i][j+1][Macro.Item.Sum.ordinal()] ==
                        result[i][j][Macro.Item.Sum.ordinal()]){
                    result[i][j+1][Macro.Item.ClassRank.ordinal()] = result[i][j][Macro.Item.ClassRank.ordinal()];
                }
            }
        }
    }

    public static void gradeRanking(int[][][] score, int[][][] result) {
        for(int i = 0; i<score.length; i++){
            for(int j=0; j<score[i].length; j++){
                result[i][j][Macro.Item.GradeRank.ordinal()] = 1;
                for(int k = 0; k<score.length; k++){
                    for(int l = 0; l<score[k].length; l++){
                        if(result[k][l][Macro.Item.Sum.ordinal()] >
                        result[i][j][Macro.Item.Sum.ordinal()]){
                            result[i][j][Macro.Item.GradeRank.ordinal()]++;
                        }
                    }
                }
            }
        }
    }


}
