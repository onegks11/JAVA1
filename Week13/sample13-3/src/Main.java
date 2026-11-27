void main() throws IOException {
    int radius;
    double area;

    radius = input.readData(); //call by name

    area = Compute.circleArea(radius); // call by value

    Output.display(radius, area);
}
