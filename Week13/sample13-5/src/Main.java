void main() throws IOException {
    int[] score;
    int sum;

    Input input = new Input();
    Compute c = new Compute();
    Output o = new Output();

    score = input.readData(Subject.values().length);
    sum = c.total(score);
    o.display(score, sum);
}
