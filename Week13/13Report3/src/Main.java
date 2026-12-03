void main() {
    Scanner input = new Scanner(System.in);

    int[][] base = new int[2][2];
    int[][] result = new int[4][4];

    System.out.println("2x2 행렬의 원소 4개를 순서대로 입력하세요:");
    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 2; j++) {
            System.out.print("[" + i + "][" + j + "] 값 : ");
            base[i][j] = input.nextInt();
        }
    }


    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 2; j++) {
            result[i][j] = base[i][j] * 1;
            result[i][j + 2] = base[i][j] * 2;
            result[i + 2][j] = base[i][j] * 3;
            result[i + 2][j + 2] = base[i][j] * 4;
        }
    }

    // 완성된 4x4 행렬 출력
    System.out.println("\n--- [완성된 4x4 행렬] ---");
    for (int i = 0; i < 4; i++) {
        for (int j = 0; j < 4; j++) {
            System.out.printf("%4d", result[i][j]);
        }
        System.out.println();
    }

}
