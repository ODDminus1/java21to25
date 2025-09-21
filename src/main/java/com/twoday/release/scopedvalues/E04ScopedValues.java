package com.twoday.release.scopedvalues;

public class E04ScopedValues {
    static final ScopedValue<String> ORGNR = ScopedValue.newInstance();
    static void main() {
        ScopedValue.where(ORGNR, "990432368").run(() -> {
            printOrgnr();
            try {
                // Ny tråd får ikke med seg verdien her
                Thread thread = Thread.startVirtualThread(E04ScopedValues::printOrgnr);
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    static void printOrgnr() {
        System.out.printf("Tråd: %s%n", Thread.currentThread());
        System.out.printf("Orgnummer: %s%n", ORGNR.get());
    }
}
