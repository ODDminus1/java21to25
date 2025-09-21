void main() {
    var myOpt = Optional.of("Uinteressant")
            .map(_ -> "Interessant");
    var myMap = Stream.of(1, 2, 3)
            .collect(Collectors.toMap(Integer::byteValue, _ -> "Unused"));

}