void main() {
    var scan = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
            .gather(Gatherers.scan(StringBuilder::new, biFunction()))
            .map(StringBuilder::toString)
            .toList();
    System.out.printf("List size: %s%n", scan.size());
    System.out.printf("Fold: %s%n", String.join("\n", scan));
}

private static BiFunction<StringBuilder, Integer, StringBuilder> biFunction() {
    return (stringBuilder, integer) ->
            stringBuilder.append(integer % 2 == 0 ? "Partall " : "Oddetall ")
                    .append(integer).append("  ");
}