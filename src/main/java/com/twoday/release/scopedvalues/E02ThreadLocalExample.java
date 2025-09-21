package com.twoday.release.scopedvalues;

import java.util.concurrent.ForkJoinPool;

public class E02ThreadLocalExample {
    private static final ThreadLocal<String> ORGNR = new ThreadLocal<>();

    static void main() throws InterruptedException {
        ForkJoinPool forkJoinPool = new ForkJoinPool(10);

        // Èn tråd setter thread local
        forkJoinPool.submit(() -> ORGNR.set("990432368"));

        // ThreadLocal verdien lekker over til en av trådene i poolen til senere operasjoner.
        for (int i = 0; i < 1_000; i++) {
            forkJoinPool.submit(E02ThreadLocalExample::printOrgnr);
        }
        Thread.sleep(1000);
    }

    private static void printOrgnr() {
        System.out.printf("Fra tråd: %s orgnr: %s%n", Thread.currentThread(), ORGNR.get());
    }
}
