void main() {
    Animal animal = new Cat();
    switch (animal) {
        case Cat _ -> System.out.println("Is cat.");
        case Dog _ -> System.out.println("Is dog.");
    }
}

sealed interface Animal permits Cat, Dog {}
record Cat() implements Animal {}
record Dog() implements Animal {}