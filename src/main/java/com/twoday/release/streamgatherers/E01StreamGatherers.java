void main() {
    var windowFixed = Stream.of(1, 2, 3, 4, 5, 6, 7, 8)
            .gather(Gatherers.windowFixed(3))
            .map(Object::toString)
            .collect(Collectors.joining(","));
    System.out.printf("Window fixed: %s%n", windowFixed);
}