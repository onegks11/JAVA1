void main() {
    int[][] data = new int[5][4];
    Scanner input = new Scanner(System.in);
    for(int row=0; row<data.length; row++){
        for(int col=0; col<data[row].length; col++){
            data[row][col] = input.nextInt();
        }
    }

    for(int row=0; row<data.length; row++){
        for(int col=0; col<data[row].length; col++){
            System.out.print(data[row][col]+" ");
        }
        System.out.println();
    }
}
