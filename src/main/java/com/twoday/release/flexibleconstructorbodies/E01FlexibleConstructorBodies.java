package com.twoday.release.flexibleconstructorbodies;

public class E01FlexibleConstructorBodies {
    static void main() {
        new Employee("Even", "Lead");
    }
}

class Person {
    final String name;
    public Person(String name) {
        this.name = name;
    }
}

class Employee extends Person {
    final String title;

    Employee(String name, String title) {
        validateName(name);
        this.title = title;
        super(name);
    }

    private static void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name may not be null or empty");
        }
    }
}

