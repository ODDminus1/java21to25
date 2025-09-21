void main() {
    var windowSliding = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
            .gather(Gatherers.windowSliding(3))
            .map(Object::toString)
            .collect(Collectors.joining(","));
    System.out.printf("Window sliding: %s%n", windowSliding);
}