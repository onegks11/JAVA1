void main() {
    Scanner input = new Scanner(System.in);


    String[][] class1 = new String[10][2];
    String[][] class2 = new String[10][2];
    String[][][] grade = {class1, class2};

    int[][][] score = new int[2][10][3];   // [0:국어, 1:영어, 2:수학]
    int[][][] result = new int[2][10][3];  // [0:총점, 1:학급등수, 2:학년등수]
    float[][] avg = new float[2][10];      // 평균

    int[] count = new int[2]; // 학생 수

    // 입력
    for (int i = 0; i < grade.length; i++) {
        System.out.print((i + 1) + "반 학생 수를 입력하세요 (최대 10명): ");
        count[i] = input.nextInt();

        for (int j = 0; j < count[i]; j++) {
            System.out.print("[" + (i + 1) + "반] " + (j + 1) + "번째 학생 학번 : ");
            grade[i][j][0] = input.next();

            System.out.print("[" + (i + 1) + "반] " + (j + 1) + "번째 학생 이름 : ");
            grade[i][j][1] = input.next();

            System.out.print("[" + (i + 1) + "반] " + grade[i][j][1] + " 학생의 국어 성적 : ");
            score[i][j][0] = input.nextInt();

            System.out.print("[" + (i + 1) + "반] " + grade[i][j][1] + " 학생의 영어 성적 : ");
            score[i][j][1] = input.nextInt();

            System.out.print("[" + (i + 1) + "반] " + grade[i][j][1] + " 학생의 수학 성적 : ");
            score[i][j][2] = input.nextInt();
            System.out.println();

            result[i][j][0] = score[i][j][0] + score[i][j][1] + score[i][j][2];
            avg[i][j] = result[i][j][0] / 3.0f;
        }
    }

    // 학급 등수 및 학년 등수계산
    for (int i = 0; i < grade.length; i++) {
        for (int j = 0; j < count[i]; j++) {
            int cRank = 1;
            int gRank = 1;

            // 같은 반 비교
            for (int k = 0; k < count[i]; k++) {
                if (result[i][k][0] > result[i][j][0]) {
                    cRank++;
                }
            }
            result[i][j][1] = cRank;

            // 전체 반 비교
            for (int otherI = 0; otherI < grade.length; otherI++) {
                for (int otherJ = 0; otherJ < count[otherI]; otherJ++) {
                    if (result[otherI][otherJ][0] > result[i][j][0]) {
                        gRank++;
                    }
                }
            }
            result[i][j][2] = gRank;
        }
    }

    // 학급 등수 기준 오름차순 정렬
    for (int i = 0; i < grade.length; i++) {
        for (int j = 0; j < count[i] - 1; j++) {
            for (int k = 0; k < count[i] - 1 - j; k++) {
                if (result[i][k][1] > result[i][k + 1][1]) {
                    String[] tempGrade = grade[i][k];
                    grade[i][k] = grade[i][k + 1];
                    grade[i][k + 1] = tempGrade;

                    int[] tempScore = score[i][k];
                    score[i][k] = score[i][k + 1];
                    score[i][k + 1] = tempScore;

                    int[] tempResult = result[i][k];
                    result[i][k] = result[i][k + 1];
                    result[i][k + 1] = tempResult;

                    // avg[i][k] 교환
                    float tempAvg = avg[i][k];
                    avg[i][k] = avg[i][k + 1];
                    avg[i][k + 1] = tempAvg;
                }
            }
        }
    }

    //결과 출력
    for (int i = 0; i < grade.length; i++) {
        System.out.println((i + 1) + "반");
        System.out.println("******************************************************************");
        System.out.println(" 학번    이름   국어    영어    수학    총점    평균    반석차     학년석차");
        System.out.println("******************************************************************");

        float classAvgSum = 0;
        for (int j = 0; j < count[i]; j++) {
            System.out.printf("%-6s %-5s %5d %7d %7d %7d %7.2f %6d %7d\n",
                    grade[i][j][0],  // 학번
                    grade[i][j][1],  // 이름
                    score[i][j][0],  // 국어
                    score[i][j][1],  // 영어
                    score[i][j][2],  // 수학
                    result[i][j][0], // 총점
                    avg[i][j],       // 평균
                    result[i][j][1], // 반석차
                    result[i][j][2]  // 학년석차
            );
            classAvgSum += avg[i][j];
        }

        System.out.println("******************************************************************");
        System.out.printf("                 학급 평균 : %.5f\n\n", classAvgSum / count[i]);
    }
}
