void main() {
    Cage cage = new Cage(new Dog());
    switch (cage) {
        case Cage(Cat _) -> System.out.println("Contains cat.");
        case Cage(Dog _) -> System.out.println("Contains dog.");
    }
}

record Cage(Animal animal) {}
sealed interface Animal permits Cat, Dog {}
record Cat() implements Animal {}
record Dog() implements Animal {}