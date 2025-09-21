package com.twoday.preview;

import java.util.concurrent.StructuredTaskScope;

public class StructuredConcurrency {
    static final ScopedValue<String> ORGNR = ScopedValue.newInstance();
    static void main() {
        ScopedValue.where(ORGNR, "990432368").run(() -> {
            printOrgnr();

            try (var scope = StructuredTaskScope.open()) {
                scope.fork(StructuredConcurrency::printOrgnr);
                scope.join();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    static String printOrgnr() {
        System.out.printf("Tråd: %s printer orgnummer: %s%n", Thread.currentThread(), ORGNR.get());
        return "Utført";
    }
}
