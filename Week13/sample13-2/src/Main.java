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

double circleArea(int r){
    double area = Math.PI * r * r;
    return  area;
}

void display(int r, double a){
    System.out.printf("원의 반지름 : %,d cm\n", r);
    System.out.printf("원의 넓이 : %,.2f cm²\n", a);
}


void main() throws IOException {
    int radius;
    double area;

    radius = readData();

    area = circleArea(radius);

    display(radius, area);
}
