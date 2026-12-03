void main() {
    Scanner scanner = new Scanner(System.in);

    String[][] morseTable = {
            {"A", ".-"},   {"B", "-..."}, {"C", "-.-."}, {"D", "-.."},  {"E", "."},
            {"F", "..-."}, {"G", "--."},  {"H", "...."}, {"I", ".."},   {"J", ".---"},
            {"K", "-.-"},  {"L", ".-.."}, {"M", "--"},   {"N", "-."},   {"O", "---"},
            {"P", ".--."}, {"Q", "--.-"}, {"R", ".-."},  {"S", "..."},  {"T", "-"},
            {"U", "..-"},  {"V", "...-"}, {"W", ".--"},  {"X", "-..-"}, {"Y", "-.--"},
            {"Z", "--.."}
    };

    System.out.print("영어 문장을 입력하세요 : ");
    String input = scanner.nextLine();

    // 소문자 입력도 처리할 수 있도록 대문자로 변환
    input = input.toUpperCase();

    System.out.print("모스 부호 변환 결과 : ");

    for (int i = 0; i < input.length(); i++) {
        char ch = input.charAt(i);

        // 공백(띄어쓰기) == 슬래시(/)
        if (ch == ' ') {
            System.out.print("/ ");
            continue;
        }


        String target = String.valueOf(ch);
        for (int j = 0; j < morseTable.length; j++) {
            if (morseTable[j][0].equals(target)) {
                System.out.print(morseTable[j][1] + " ");
                break;
            }
        }
    }
    System.out.println();

}
