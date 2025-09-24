package com.twoday.preview;

import java.util.function.Supplier;

public class E03StableValues {

    static void main() {
        stableValuesMethods();
        stableSupplier();
    }


    static final StableValue<String> STABLE_STRING = StableValue.of();

    private static void stableValuesMethods() {

        boolean isSet = STABLE_STRING.isSet();
        System.out.printf("Was set: %s%n", isSet);

        String orElse = STABLE_STRING.orElse("other");
        System.out.printf("Returned from orElse: %s%n", orElse);

        STABLE_STRING.orElseSet(() -> "new value");

        boolean couldSet = STABLE_STRING.trySet("won't be used");
        System.out.printf("Could be set here: %s%n", couldSet);

        System.out.printf("Stored value: %s%n%n", STABLE_STRING.orElse("also won't be used"));
    }


    static final Supplier<String> STABLE_SUPPLIER = StableValue.supplier(() -> {
        System.out.println("Supplier is being run now!");
        return "Stable supplier result";
    });

    private static void stableSupplier() {

        System.out.printf("First iteration supplier returned: %s%n", STABLE_SUPPLIER.get());
        System.out.printf("Second iteration supplier returned: %s%n", STABLE_SUPPLIER.get());
    }
}
