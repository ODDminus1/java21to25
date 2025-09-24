void main() {
    IntStream ints = new Random().ints(100);

    AtomicInteger previous = new AtomicInteger();
    ints.map(i -> {
        int i1 = previous.get() - i;
        previous.set(i);
        return i1;
    }).forEach(IO::println);
}