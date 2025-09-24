
void main() {
    IO.println("\nPrimitive in instanceof");
    primitiveInInstanceOf(127);
    primitiveInInstanceOf(128);
    primitiveInInstanceOf(2.5);

    IO.println("\nPrimitive in switch");
    primitiveInSwitch(127);
    primitiveInSwitch(128);

    IO.println("\nPrimitive in record pattern");
    primitiveInRecordPattern(127);
    primitiveInRecordPattern(128);
    primitiveInRecordPattern(2.5);
}

private void primitiveInInstanceOf(double number) {
    if (number instanceof byte b) {
        IO.println(b + " is a byte");
    } else if (number instanceof int i) {
        IO.println(i + " is a int");
    } else if (number instanceof double d) {
        IO.println(d + " is a double");
    }
}

private static void primitiveInSwitch(int number) {
    switch (number) {
        case 0 -> IO.println("zero");
        case 1 -> IO.println("one");
        case 2 -> IO.println("two");
        // Kan nå gjøre følgende:
        case byte b -> IO.println("unknown byte " + b);
        case int i when i < 1_000 -> IO.println("unknown int " + i);
        case int i -> IO.println("unknown large number " + i);
    }
}

private void primitiveInRecordPattern(double number) {
    var myNumber = new MyNumber(number);
    if (myNumber instanceof MyNumber(byte b)) {
        IO.println("myNumber contains a byte with value " + b);
    } else if (myNumber instanceof MyNumber(int i)) {
        IO.println("myNumber contains an int with value " + i);
    } else if (myNumber instanceof MyNumber(double d)) {
        IO.println("myNumber contains a double with value " + d);
    }
}

record MyNumber(double i) {}
