void main() {
    var integers = new ArrayDeque<>(List.of(3, 2, 1));

    var x = integers.pop();
    var _ = integers.pop();
    var _ = integers.pop();

    System.out.printf("x: %s%n", x);
}