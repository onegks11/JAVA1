void main() {
    Scanner input = new Scanner(System.in);
    String[][] timetable = new String[6][5];
    boolean[][] isFilled = new boolean[6][5]; // 수업 등록 여부
    String[] days = {"월", "화", "수", "목", "금"};

    // "-" (공강)
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 5; j++) {
            timetable[i][j] = "-";
        }
    }

    while (true) {
        System.out.println("\n=== 시간표 입력 (종료하려면 요일에 0 입력) ===");
        System.out.print("요일을 선택하세요 (1:월, 2:화, 3:수, 4:목, 5:금, 0:종료) : ");
        int day = input.nextInt();

        if (day == 0) {
            System.out.println("시간표 작성을 종료합니다.");
            break;
        }

        if (day < 1 || day > 5) {
            System.out.println("잘못된 요일입니다. 1~5 사이의 숫자를 입력하세요.");
            continue;
        }

        System.out.print("교시를 선택하세요 (1~6교시) : ");
        int period = input.nextInt();

        if (period < 1 || period > 6) {
            System.out.println("잘못된 교시입니다. 1~6 사이의 숫자를 입력하세요.");
            continue;
        }

        int row = period - 1;
        int col = day - 1;

        if (isFilled[row][col] == true) {
            System.out.println("[중복 오류] " + days[col] + "요일 " + period + "교시에는 이미 '" + timetable[row][col] + "' 수업이 등록되어 있습니다.");
            continue;
        }

        System.out.print("수업명을 입력하세요 : ");
        String subject = input.next();

        timetable[row][col] = subject;
        isFilled[row][col] = true; // 해당 칸이 채워졌다고 표시

        // 전체 시간표 출력
        System.out.println("\n======================= [ 이번 학기 시간표 ] =======================");
        System.out.println("교시      월          화          수          목          금");
        System.out.println("--------------------------------------------------------------------");

        for (int i = 0; i < 6; i++) {
            System.out.print((i + 1) + "교시     ");

            for (int j = 0; j < 5; j++) {
                String word = timetable[i][j];
                System.out.print(word);

                int width = 0;
                for (int k = 0; k < word.length(); k++) {
                    char ch = word.charAt(k);
                    if (ch >= '가' && ch <= '힣') {
                        width += 2;
                    } else {
                        width += 1;
                    }
                }

                int spaces = 12 - width;
                for (int s = 0; s < spaces; s++) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        System.out.println("====================================================================");
    }
}