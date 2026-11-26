void main() {
    final int TITLE=0;
    final int AUTHOR=1;
    String[][] book = {{"어서와 JAVA는 처음이지", "쉽게 배우는 자료구조"}, {"천인국", "윤병로"}};
    int[] pages = {230, 330};
    float[] price = {28000.0f, 32000.0f};

    for(int i = 0; i<book.length; i++){
        System.out.printf("%s\n\t저자: %s\n\t페이지 수: %d 쪽\n\t가격: %,.0f원\n",
                    book[TITLE][i], book[AUTHOR][i], pages[i], price[i]);
        System.out.println();
    }
}
