void main() {
    var myList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    var size = 0;
    for (var _ : myList) {
        size++;
        // System.out.printf("_: %s%n", _); // <-- Går ikke. Underscore kan ikke leses som variabel
    }
    System.out.printf("Size %s", size);
}