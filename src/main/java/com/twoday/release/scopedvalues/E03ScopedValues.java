package com.twoday.release.scopedvalues;

public class E03ScopedValues {
    static final ScopedValue<String> ORGNR = ScopedValue.newInstance();
    static void main() {

        ScopedValue.where(ORGNR, "990432368").run(() -> {
            System.out.printf("Inni scope: %s%n", ORGNR.get());
            metodeInniScope();
        });

        try {
            System.out.printf("Prøver utenfor scope: %s%n", ORGNR.get());
        } catch (Exception e) {
            System.out.printf("Utenfor scope: %s%n", e.getMessage());
        }
    }

    private static void metodeInniScope() {
        System.out.printf("Metode inni scope %s%n", ORGNR.get());
    }
}
