import static java.util.stream.Collectors.joining;

void main() {
    var result = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9)
            .gather(new MyGatherer())
            .toList();
    System.out.printf("List size: %s%n", result.size());
    System.out.printf("Result: %s%n", String.join("\n", result));
}

class MyGatherer implements Gatherer<Integer, List<Integer>, String> {
    @Override
    public Supplier<List<Integer>> initializer() {
        return ArrayList::new;
    }

    @Override
    public Integrator<List<Integer>, Integer, String> integrator() {
        return (list, element, downstream) -> {
            list.add(element);
            if (list.size() < 3) {
                return true;
            } else {
                String collect = list.stream()
                        .map(String::valueOf)
                        .collect(joining(" og "));
                list.clear();
                return downstream.push(collect);
            }
        };
    }

    @Override
    public BinaryOperator<List<Integer>> combiner() {
        return Gatherer.super.combiner();
    }

    @Override
    public BiConsumer<List<Integer>, Downstream<? super String>> finisher() {
        return Gatherer.super.finisher();
    }

    @Override
    public <RR> Gatherer<Integer, ?, RR> andThen(Gatherer<? super String, ?, ? extends RR> that) {
        return Gatherer.super.andThen(that);
    }
}
